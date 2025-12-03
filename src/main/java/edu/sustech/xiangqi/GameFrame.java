package edu.sustech.xiangqi;

import edu.sustech.xiangqi.model.ai.AiPlayer;
import edu.sustech.xiangqi.model.ChessBoardModel;
import edu.sustech.xiangqi.model.ai.Move;
import edu.sustech.xiangqi.model.ai.RandomAiPlayer;
import edu.sustech.xiangqi.ui.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GameFrame extends JFrame {
    //游戏框
    private ChessBoardModel model;
    private ChessBoardPanel boardPanel;
    private BackgroundPanel bgpanel;

    private JButton restartButton; //1、加入重启的按钮
    private JLabel timerLabel; //3、加入计时器
    private JLabel statusLabel;//4、状态板（显示将军或者游戏结束）
    private MoveTagColumn redTags;
    private MoveTagColumn blackTags;
    private javax.swing.Timer switchTimer;
    private CardButton redCard;
    private CardButton blackCard;

    private AiPlayer blackAi;  // 只给黑方用
    private boolean blackIsAi = false;   // 人机对战：黑方 AI


    private javax.swing.Timer turnTimer;
    private long turnStartMillis;
    private final JFrame mainMenu;   // 主界面引用


    public GameFrame(boolean AiMode, MainFrame main) {
        super("中国象棋");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        blackIsAi = AiMode;
        mainMenu = main;

        turnTimer = new javax.swing.Timer(1000, e-> updateTimerLabel());

        bgpanel = new BackgroundPanel();
        bgpanel.setLayout(null);

        //todo: status标签，指示游戏是否结束，将军时出现check
        statusLabel = new JLabel();
        statusLabel.setBounds(365,50,200,30);
        statusLabel.setFont(new Font("楷体", Font.BOLD, 28));
        statusLabel.setForeground(Color.black); // 黑色字体
        statusLabel.setText("777");
        bgpanel.add(statusLabel);

        //加入棋盘
        model = new ChessBoardModel();
        boardPanel = new ChessBoardPanel(model, this);
        boardPanel.setOpaque(false);

        Dimension boardSize = boardPanel.getPreferredSize();
        boardPanel.setBounds(400,30, boardSize.width, boardSize.height);
        bgpanel.add(boardPanel);


        //todo: 计时器显示标签
        timerLabel = new JLabel();
        timerLabel.setBounds(1100,200,200,30);
        timerLabel.setFont(new Font("楷体", Font.BOLD, 26));
        timerLabel.setForeground(new Color(200, 220, 255)); // 冷色字体

//        bgpanel.add(timerLabel);

        //2、重启按钮
        restartButton = new RoundButton("重新开始");
        restartButton.setBounds(1100,50,200,50);
        restartButton.setFont(new Font("楷体", Font.BOLD, 26 ));
        restartButton.addActionListener(e -> restartGame());
        restartButton.setVisible(false);
        bgpanel.add(restartButton);



        // 加入两个“最近三步”棋谱标签列
        redTags = new MoveTagColumn();
        redTags.setBounds(50, 700, 140, 120);   // 位置和大小你自己调
        bgpanel.add(redTags);
        redTags.setActive(true);

        blackTags = new MoveTagColumn();
        blackTags.setBounds(1300, 130, 140, 120);
        bgpanel.add(blackTags);
        blackTags.setActive(false);

        //加入圆角卡牌
        blackCard = new CardButton("");
//                "<html><div style='text-align:center;'>"
//                        + "<span style='font-size:20px;color:#000;'>暂停</span><br/>"
//                        + "<span style='font-size:14px;color:#555;'>打开菜单</span>"
//                        + "</div></html>"
        blackCard.setBounds(1150, 100, 140, 180); // 自己调位置
        Image img = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\4.jpg").getImage();
        blackCard.setBackgroundImage(img);
        blackCard.setActive(false);
        blackCard.addActionListener(e -> showPauseMenu());  // 点击事件
        bgpanel.add(blackCard);

        redCard = new CardButton("");
//                "<html><div style='text-align:center;'>"
//                        + "<span style='font-size:20px;color:#000;'>暂停</span><br/>"
//                        + "<span style='font-size:14px;color:#555;'>打开菜单</span>"
//                        + "</div></html>");
        redCard.setActive(true);
        redCard.setBounds(200, 670, 140, 180); // 自己调位置
        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\17.jpg").getImage();
        redCard.setBackgroundImage(img2);
        bgpanel.add(redCard);

        setContentPane(bgpanel);
        setSize(1500, 950);
        setLocationRelativeTo(null);
        startTurnTimer();
        setVisible(true);
        this.blackAi = new RandomAiPlayer(); // 先用随机 AI
    }

    private PauseOverlay pauseOverlay;
    private boolean paused = false;

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    private void showPauseMenu() {
        if (pauseOverlay == null) {
            pauseOverlay = new PauseOverlay(
                    this::hidePauseMenu,
                    () -> {hidePauseMenu(); restartGame();},
                    this::backtoMainMenu,
            () -> {model.undo(model.isRedTurn());
                    boardPanel.repaint();
                    updatestatusLabel();
                hidePauseMenu();
                updateActive(model.isRedTurn());
                remainTags();
                });
        };

        setPaused(true);

        JRootPane root = getRootPane();
        root.setGlassPane(pauseOverlay);
        pauseOverlay.setVisible(true);
        pauseOverlay.requestFocusInWindow();
    }

    private void hidePauseMenu() {
        setPaused(false);
        if (pauseOverlay != null) {
            pauseOverlay.setVisible(false);
        }
    }

    private void backtoMainMenu() {
        // 先把暂停菜单藏掉
        hidePauseMenu();
        // 显示主界面
        if (mainMenu != null) {
            mainMenu.setVisible(true);
        }
        // 关闭当前对局窗口
        GameFrame.this.dispose();
    }

    private void updateLastThreeTags() {
        List<String> all = model.getRecorder().getRecords();
        if (all.isEmpty()) return;
        // 最后一条就是刚刚走的那一步
        String lastMove = all.get(all.size() - 1);
        int index = all.size();
        // 谁刚刚走完？
        boolean lastMoveRed = !model.isRedTurn(); // 因为 movePiece 之后轮到对方
        if (lastMoveRed) {
            redTags.addMove(index+" "+lastMove);
        } else {
            blackTags.addMove(index+" "+lastMove);
        }
        // 设置哪一方是“当前方”（不透明）
        updateActive(lastMoveRed);
        scheduleSwitchActiveAfterDelay();
    }

    private void remainTags() {
        List<String> all = model.getRecorder().getRecords();
        int index = all.size();
        boolean red = model.isRedTurn(); // 红方悔棋，isredturn,
        if (index>=6) {
            String lastMove = all.get(index-6);
            if (red) {
                redTags.deleteMove(index-5+" "+lastMove);
            } else {
                blackTags.deleteMove(index-5 + " " +lastMove);
            }
        }else {
            if (red) {
                redTags.deleteMove("");
            } else {
                blackTags.deleteMove("");
            }
        }
    }

    private void updateActive(boolean red) {
        redTags.setActive(red);
        redCard.setActive(red);
        blackTags.setActive(!red);
        blackCard.setActive(!red);
    }


    private void scheduleSwitchActiveAfterDelay() {
        // 如果上一次的计时还没跑完，先停掉
        if (switchTimer != null && switchTimer.isRunning()) {
            switchTimer.stop();
        }

        switchTimer = new javax.swing.Timer(800, e -> {
            boolean redToMove = model.isRedTurn(); // 当前该谁走
            updateActive(redToMove);
        });
        switchTimer.setRepeats(false); // 只执行一次
        switchTimer.start();
    }



    public void restartGame(){
        model.resetGame();
        boardPanel.repaint();
        updatestatusLabel();
        restartButton.setVisible(false);
//        startTurnTimer();
    }

    public void endGame(){
        //显示哪一方获胜
        stopTurnTimer();
        updatestatusLabel();
    }


    private void updatestatusLabel(){
//        System.out.println(
//                "redTurn=" + model.isRedTurn()
//                        + ", redInCheck=" + model.isInCheck(true)
//                        + ", blackInCheck=" + model.isInCheck(false)
//                        + ", isCurrentSideInCheck=" + model.isCurrentSideInCheck()
//        );

        if (model.showGameState() == ChessBoardModel.GameState.RED_WIN){statusLabel.setText("红方胜利！");}
        else if (model.showGameState() == ChessBoardModel.GameState.BLACK_WIN){statusLabel.setText("黑方胜利！");}
        else if (model.isCurrentSideInCheck()){statusLabel.setText("将军！");}
        else {statusLabel.setText("");}
    }

    private void startTurnTimer(){
        turnStartMillis = System.currentTimeMillis();
        timerLabel.setText("用时： 0秒");
        turnTimer.restart();
    }

    public void stopTurnTimer(){
        if (model.showGameState() != ChessBoardModel.GameState.ONGOING){
            turnTimer.stop();
        }
    }

    private void updateTimerLabel(){
        long now = System.currentTimeMillis();
        long elapsedSeconds = (now - turnStartMillis) / 1000;
        timerLabel.setText("用时： " + elapsedSeconds + "秒");
    }


    public void onMoveSuccess(){
        updatestatusLabel();
        updateLastThreeTags();
        ChessBoardModel.GameState state = model.showGameState();
        if (state != ChessBoardModel.GameState.ONGOING){
            endGame();
            restartButton.setVisible(true);
        }
        if (blackIsAi && !model.isRedTurn()) {
            triggerAiMove();
        }
        //加入红方或者黑方胜利的判断和显示
        }

    private void triggerAiMove() {
        if (blackAi == null) return;

        new Thread(() -> {
            try {
                // 稍微等一会儿，看起来更自然
                Thread.sleep(2000);

                Move aiMove = blackAi.decideMove(model);
                if (aiMove == null) return; // 没步可走

                // 真正执行走棋必须在 EDT 上做（线程安全 + UI 刷新）
                SwingUtilities.invokeLater(() -> {
                    boolean moved = model.movePiece(
                            aiMove.piece,
                            aiMove.toRow,
                            aiMove.toCol
                    );
                    if (moved) {
                        // 通知棋盘重绘 + 触发下一轮逻辑
                        boardPanel.repaint();
                        onMoveSuccess(); // 再调用一次，可能轮到红方 & 检查胜负
                    }
                });
            } catch (InterruptedException ignored) {}
        }).start();
    }
    }
