package edu.sustech.xiangqi.Game;

import edu.sustech.xiangqi.frame.CompePanel;
import edu.sustech.xiangqi.frame.RootFrame;
import edu.sustech.xiangqi.frame.SettingsPanel;
import edu.sustech.xiangqi.model.ChessBoardModel;
import edu.sustech.xiangqi.ui.*;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

public abstract class GameFrame extends JFrame {
    protected Object backtoMainMenu;
    //游戏框
    ChessBoardModel model;
    ChessBoardPanel boardPanel;
    BackgroundPanel bgpanel;

    JButton restartButton; //1、加入重启的按钮
    protected JLabel timerLabel; //3、加入计时器
    JLabel statusLabel;//4、状态板（显示将军或者游戏结束）
    private MoveTagColumn redTags;
    private MoveTagColumn blackTags;
    private javax.swing.Timer switchTimer;
    private CardButton redCard;
    private CardButton blackCard;


    private javax.swing.Timer turnTimer;
    private long turnStartMillis;
    JFrame rootFrame;   // 主界面引用


    public GameFrame(CompePanel compePanel) {
        super("中国象棋");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        compePanel.setVisible(false);
        bgpanel = new BackgroundPanel();
        bgpanel.setLayout(null);

        //1、重启按钮
        restartButton = new RoundButton("重新开始");
        restartButton.setBounds(1200,800,200,50);
        restartButton.setFont(new Font("楷体", Font.BOLD, 26 ));
        restartButton.addActionListener(e -> restartGame());
        restartButton.setVisible(false);
        bgpanel.add(restartButton);

        //加入棋盘
        model = new ChessBoardModel();
//        model.setPiece1();
        initStatusLabel();
        boardPanel = new ChessBoardPanel(model, this);
        boardPanel.setOpaque(false);
        boardPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        boardPanel.add(statusLabel, gbc);
        Dimension boardSize = boardPanel.getPreferredSize();
        boardPanel.setBounds(400,30, boardSize.width, boardSize.height);
        bgpanel.add(boardPanel);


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
        String num = SettingsPanel.getSelectedEnvironment();
        ImageIcon icon = SettingsPanel.envImageMap.get(num);
        Image img2 = icon.getImage();
        redCard.setBackgroundImage(img2);
        bgpanel.add(redCard);

        setContentPane(bgpanel);
        setSize(1500, 950);
        setLocationRelativeTo(null);
        setVisible(true);

    }

    PauseOverlay pauseOverlay;
    private boolean paused = false;

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    protected void showPauseMenu() {
        if (pauseOverlay == null) {
                {pauseOverlay = new PauseOverlay(
                        this::hidePauseMenu,
                        () -> {hidePauseMenu(); restartGame();},
                        this::backtoMainMenu,
                () -> {solveRegret();},
                        false);}
        };
        setPaused(true);
        JRootPane root = getRootPane();
        root.setGlassPane(pauseOverlay);
        pauseOverlay.setVisible(true);
        pauseOverlay.requestFocusInWindow();
    }

    protected abstract void solveRegret();

    void hidePauseMenu() {
        setPaused(false);
        if (pauseOverlay != null) {
            pauseOverlay.setVisible(false);
        }
    }

    private void backtoMainMenu() {
        // 先把暂停菜单藏掉
        hidePauseMenu();
        // 显示主界面
        if (rootFrame != null) {
            rootFrame.setVisible(true);
        }else {
            rootFrame = new RootFrame();
        }
        // 关闭当前对局窗口
        GameFrame.this.dispose();
    }

    void updateLastThreeTags() {
        List<String> all = model.getMoveRecorder().getRecords();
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

    void remainTags() {
        List<String> all = model.getMoveRecorder().getRecords();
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

    public void clearTags(){
        blackTags.clear();
        redTags.clear();
    }

    void updateActive(boolean red) {
        redTags.setActive(red);
        redCard.setActive(red);
        blackTags.setActive(!red);
        blackCard.setActive(!red);
    }


    protected void initStatusLabel() {
        statusLabel = new JLabel("", SwingConstants.CENTER);
        statusLabel.setOpaque(true);
        statusLabel.setBackground(new Color(255, 255, 255, 180)); // 180 是透明度，0~255
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 28f));
        statusLabel.setForeground(Color.BLACK);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        statusLabel.setVisible(false);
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
        clearTags();
//        startTurnTimer();
    }

    public void endGame(){
        //显示哪一方获胜
        updatestatusLabel();
        restartButton.setVisible(true);
    }


    void updatestatusLabel(){
        if (model.showGameState() == ChessBoardModel.GameState.RED_WIN){statusLabel.setText("红方胜利！");statusLabel.setVisible(true);}
        else if (model.showGameState() == ChessBoardModel.GameState.BLACK_WIN){statusLabel.setText("黑方胜利！");statusLabel.setVisible(true);}
        else if (model.isCurrentSideInCheck()){statusLabel.setText("将军！");statusLabel.setVisible(true);}
        else {statusLabel.setText("");statusLabel.setVisible(false);}
    }

    public abstract void onMoveSuccess();
}
