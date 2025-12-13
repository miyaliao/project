package edu.sustech.xiangqi.Game;

import edu.sustech.xiangqi.frame.CompePanel;
import edu.sustech.xiangqi.model.ChessBoardModel;

import javax.swing.*;
import java.awt.*;

public class LimitGame extends GameFrame {
    private JLabel blacktimerLabel; //3、加入计时器
    private JLabel redtimerLabel; //3、加入计时器
    private javax.swing.Timer blackTimer;
    private javax.swing.Timer turnTimer;
    private long turnStartMillis;

    // 一共 6 分钟
    private static final int TOTAL_SECONDS = 6 * 60;

    // 剩余时间（秒）
    private int redRemain = TOTAL_SECONDS;
    private int blackRemain = TOTAL_SECONDS;

    // 用来每秒更新一次的 Swing Timer
    private Timer clockTimer;




    public LimitGame(CompePanel compePanel) {
        super(new CompePanel());

        blacktimerLabel = new JLabel();
        blacktimerLabel.setBounds(1190,300,220,40);
        blacktimerLabel.setFont(new Font("楷体", Font.BOLD, 26));
        blacktimerLabel.setForeground(Color.BLACK); // 冷色字体
        blacktimerLabel.setOpaque(true);
        blacktimerLabel.setBackground(new Color(245, 235, 210, 240)); // 180 是透明度，0~255

        blacktimerLabel.setHorizontalAlignment(SwingConstants.CENTER); // 水平居中（关键）
        blacktimerLabel.setVerticalAlignment(SwingConstants.CENTER);   // 垂直居中（关键）

        bgpanel.add(blacktimerLabel);

        redtimerLabel = new JLabel();
        redtimerLabel.setBounds( 120,600,220,40);
        redtimerLabel.setFont(new Font("楷体", Font.BOLD, 26));
        redtimerLabel.setForeground(Color.black); // 冷色字体
        redtimerLabel.setOpaque(true);
        redtimerLabel.setBackground(new Color(245, 235, 210, 240)); // 180 是透明度，0~255

        redtimerLabel.setHorizontalAlignment(SwingConstants.CENTER); // 水平居中（关键）
        redtimerLabel.setVerticalAlignment(SwingConstants.CENTER);   // 垂直居中（关键）

        bgpanel.add(redtimerLabel);

        clockTimer = new Timer(1000, e -> updateClock()); // 每 1s 调一次 updateClock()
        clockTimer.start();

        updateClockLabels();
    }

    private void updateClock() {
        // 如果棋已经结束，停止计时
        if (model.showGameState() != ChessBoardModel.GameState.ONGOING) {
            clockTimer.stop();
            return;
        }

        if (isPaused()){clockTimer.stop();}
        else {clockTimer.start();}

        // 根据当前轮到谁，扣谁的时间
        if (model.isRedTurn()) {           // 下面会教你加 isRedTurn()
            if (redRemain > 0) redRemain--;
        } else {
            if (blackRemain > 0) blackRemain--;
        }

        // 刷新标签文字
        updateClockLabels();

        // 超时判负（可按你自己的规则改）
        if (redRemain == 0 || blackRemain == 0) {
            clockTimer.stop();
            if (redRemain == 0) {
                model.setGameState(ChessBoardModel.GameState.BLACK_WIN);
                endGame();
            } else {
                 model.setGameState(ChessBoardModel.GameState.RED_WIN);
                 endGame();
            }
        }
    }

    private void updateClockLabels() {
        redtimerLabel.setText("红方剩余：" + formatSeconds(redRemain));
        blacktimerLabel.setText("黑方剩余：" + formatSeconds(blackRemain));
    }

    // 把秒数格式化成 mm:ss，例如 05:23
    private String formatSeconds(int totalSec) {
        int min = totalSec / 60;
        int sec = totalSec % 60;
        return String.format("%02d:%02d", min, sec);
    }


    @Override
    protected void solveRegret() {
        model.undo(model.isRedTurn());
        boardPanel.repaint();
        super.updatestatusLabel();
        hidePauseMenu();
        updateActive(model.isRedTurn());
        remainTags();
    }

    @Override
    void updatestatusLabel(){
        if (model.showGameState() == ChessBoardModel.GameState.RED_WIN){statusLabel.setText("红方胜利！");statusLabel.setVisible(true);}
        else if (model.showGameState() == ChessBoardModel.GameState.BLACK_WIN){statusLabel.setText("黑方胜利！");statusLabel.setVisible(true);}
        else if (model.isCurrentSideInCheck()){statusLabel.setText("将军！");statusLabel.setVisible(true);}
        else {statusLabel.setText("");statusLabel.setVisible(false);}
    }

    @Override
    public void onMoveSuccess() {
        updatestatusLabel();
        updateLastThreeTags();
        ChessBoardModel.GameState state = model.showGameState();
        if (state != ChessBoardModel.GameState.ONGOING){
            endGame();
            restartButton.setVisible(true);
        }
    }

    @Override
    public void endGame(){
        //显示哪一方获胜
        updatestatusLabel();
        restartButton.setVisible(true);
        updateClock();
    }

    @Override
    void hidePauseMenu() {
        setPaused(false);
        if (super.pauseOverlay != null) {
            pauseOverlay.setVisible(false);
        }
        updateClock();
    }


    public static void main(String[] args) {
        LimitGame lg = new LimitGame(new CompePanel());
    }


}