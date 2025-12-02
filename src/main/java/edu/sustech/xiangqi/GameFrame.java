package edu.sustech.xiangqi;

import edu.sustech.xiangqi.model.ChessBoardModel;
import edu.sustech.xiangqi.ui.*;

import javax.swing.*;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GameFrame extends JFrame {
    //游戏框
    private ChessBoardModel model;
    private ChessBoardPanel boardPanel;
    private BackgroundPanel bgpanel;

    private JButton restartButton; //1、加入重启的按钮
    private JLabel turnLabel; //2、加入显示回合下棋的标签
    private JLabel timerLabel; //3、加入计时器
    private JLabel statusLabel;//4、状态板（显示将军或者游戏结束）
    private MoveTagColumn redTags;
    private MoveTagColumn blackTags;
    private javax.swing.Timer switchTimer;
    private CardButton redCard;
    private CardButton blackCard;


//    private

    private javax.swing.Timer turnTimer;
    private long turnStartMillis;


    public GameFrame() {
        super("中国象棋");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        turnTimer = new javax.swing.Timer(1000, e-> updateTimerLabel());

        bgpanel = new BackgroundPanel();
        bgpanel.setLayout(null);

        //加入棋盘
        model = new ChessBoardModel();
        boardPanel = new ChessBoardPanel(model, this);
        boardPanel.setOpaque(false);

        Dimension boardSize = boardPanel.getPreferredSize();
        boardPanel.setBounds(400,30, boardSize.width, boardSize.height);
        bgpanel.add(boardPanel);

        //2、重启按钮
        restartButton = new RoundButton("重新开始");
        restartButton.setBounds(1100,50,200,50);
        restartButton.setFont(new Font("楷体", Font.BOLD, 26 ));
        restartButton.addActionListener(e -> restartGame());
//        bgpanel.add(restartButton);

        //3、回合显示标签
        turnLabel = new JLabel();
        turnLabel.setBounds(1100,150,200,30);
        turnLabel.setFont(new Font("楷体", Font.BOLD, 26));
        turnLabel.setForeground(new Color(255, 230, 180)); // 暖色字体
//        bgpanel.add(turnLabel);
        //

        //4、计时器显示标签
        timerLabel = new JLabel();
        timerLabel.setBounds(1100,200,200,30);
        timerLabel.setFont(new Font("楷体", Font.BOLD, 26));
        timerLabel.setForeground(new Color(200, 220, 255)); // 冷色字体
//        bgpanel.add(timerLabel);

        //5、status标签，指示游戏是否结束，将军时出现check,
        //将死时出现game over
        statusLabel = new JLabel();
        statusLabel.setBounds(450,200,200,30);
        statusLabel.setFont(new Font("楷体", Font.BOLD, 28));
        statusLabel.setForeground(new Color(255, 230, 180)); // 暖色字体
//        bgpanel.add(statusLabel);

        // 6、加入两个“最近三步”棋谱标签列
        redTags = new MoveTagColumn();
        redTags.setBounds(50, 700, 140, 120);   // 位置和大小你自己调
        bgpanel.add(redTags);
        redTags.setActive(true);

        blackTags = new MoveTagColumn();
        blackTags.setBounds(1300, 130, 140, 120);
        bgpanel.add(blackTags);
        blackTags.setActive(false);

        //7、加入圆角卡牌
        blackCard = new CardButton("");
//                "<html><div style='text-align:center;'>"
//                        + "<span style='font-size:20px;color:#000;'>暂停</span><br/>"
//                        + "<span style='font-size:14px;color:#555;'>打开菜单</span>"
//                        + "</div></html>"
        blackCard.setBounds(1150, 100, 140, 180); // 自己调位置
        Image img = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\4.jpg").getImage();
        blackCard.setBackgroundImage(img);
        blackCard.setActive(false);
//        pauseCard.addActionListener(e -> showPauseMenu());  // 点击事件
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
        blackCard.addActionListener(e -> showPauseMenu());  // 点击事件
        bgpanel.add(redCard);


        setContentPane(bgpanel);
        setSize(1500, 950);
        setLocationRelativeTo(null);
        updateTurnLabel();
        startTurnTimer();
        setVisible(true);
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
                    this::backtoMainMenu);
//                    () -> boardPanel.undo());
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
    private void backtoMainMenu(){
        //todo:回到主界面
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
        redTags.setActive(lastMoveRed);
        redCard.setActive(lastMoveRed);
        blackTags.setActive(!lastMoveRed);
        blackCard.setActive(!lastMoveRed);
        scheduleSwitchActiveAfterDelay();

    }

    private void scheduleSwitchActiveAfterDelay() {
        // 如果上一次的计时还没跑完，先停掉
        if (switchTimer != null && switchTimer.isRunning()) {
            switchTimer.stop();
        }

        switchTimer = new javax.swing.Timer(800, e -> {
            boolean redToMove = model.isRedTurn(); // 当前该谁走
            redTags.setActive(redToMove);
            redCard.setActive(redToMove);
            blackTags.setActive(!redToMove);
            blackCard.setActive(!redToMove);
        });
        switchTimer.setRepeats(false); // 只执行一次
        switchTimer.start();
    }



    public void restartGame(){
        model.resetGame();
        boardPanel.repaint();
//        updateTurnLabel();
//        startTurnTimer();
    }

    public void endGame(){
        //显示哪一方获胜
        stopTurnTimer();
//        updatestatusLabel();
    }

    private void updateTurnLabel(){
        if (model.isRedTurn()){
            turnLabel.setForeground(Color.RED);
            turnLabel.setText("当前回合：红方");
        }else {
            turnLabel.setForeground(Color.BLACK);
            turnLabel.setText("当前回合：黑方");
        }
    }

    private void updatestatusLabel(){
        if (model.showGameState() != ChessBoardModel.GameState.ONGOING){statusLabel.setText("游戏结束！");}
        if (model.showIncheck()){statusLabel.setText("将军！");}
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

//    public void onTurnChanged(){
//        updateTurnLabel();
////        startTurnTimer();
//    }

    public void onMoveSuccess(){
        updateTurnLabel();
        updatestatusLabel();
        updateLastThreeTags();
        //startTurnTimer;

        ChessBoardModel.GameState state = model.showGameState();

        if (state != ChessBoardModel.GameState.ONGOING){
            endGame();
        }
        //加入红方或者黑方胜利的判断和显示
        }
    }
