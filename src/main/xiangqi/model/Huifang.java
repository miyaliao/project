package xiangqi.model;

import xiangqi.ui.ChessBoardPanel;
import xiangqi.model.piece.AbstractPiece;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;

public class Huifang extends JFrame {//这个是用来做回访的

    private javax.swing.Timer autoTimer;   //周：只保留 Swing Timer，自动播放用的计时器
    private JLabel statusLabel;

    private ChessBoardModel model;//周：数据层
    private ChessBoardPanel boardPanel;
    private List<String> moves;// 周：回放记录（每一步）
    private int index = 0;// 周：当前播放到第几步

    private boolean isPlaying = false;  // 是否正在自动播放
    private boolean isclassical;

    public Huifang(File movesFile, boolean isclassical) {

        super("棋局回放");
        setSize(1500, 950);
        setLocationRelativeTo(null);//周：居中显示
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.isclassical = isclassical;
        // 1. 创建棋盘模型
        model = new ChessBoardModel();
        if (isclassical){
            model.setPiece1();
        }
        else {model.resetGame();}

        // 2. 棋盘面板，负责画期盼和棋子
        boardPanel = new ChessBoardPanel(model, null);
        boardPanel.setBounds(300, 50, 800, 800);
        add(boardPanel);

        // 3. 加载回放文件
        try {
            moves = Files.readAllLines(movesFile.toPath(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "回放文件读取失败！");
            moves = java.util.Collections.emptyList();
        }

        // --- 按钮区 ---
        JButton nextBtn = new JButton("下一步");
        nextBtn.setBounds(1150, 200, 100, 50);
        nextBtn.addActionListener(e -> playNext());
        add(nextBtn);

        JButton prevBtn = new JButton("上一步");
        prevBtn.setBounds(1150, 260, 100, 50);
        prevBtn.addActionListener(e -> playPrev());
        add(prevBtn);

        JButton autoBtn = new JButton("播放");
        autoBtn.setBounds(1150, 360, 100, 50);
        add(autoBtn);

        autoBtn.addActionListener(e -> {
            if (!isPlaying) {
                // 开始自动播放
                autoTimer = new javax.swing.Timer(800, ee -> playNext());
                autoTimer.start();
                isPlaying = true;
                autoBtn.setText("暂停");
            } else {
                // 暂停
                autoTimer.stop();
                isPlaying = false;
                autoBtn.setText("播放");
            }
        });

        JButton backBtn = new JButton("返回");
        backBtn.setBounds(1150, 430, 100, 50);
        backBtn.addActionListener(e -> {
            if (autoTimer != null) autoTimer.stop();
            this.dispose();
        });
        add(backBtn);

        setVisible(true);
    }

    //周：播放下一步
    private void playNext() {

        if (index >= moves.size()) {
            if (autoTimer != null)
            {
                autoTimer.stop();
            }
            isPlaying = false;
            return;
        }

        applyMove(moves.get(index));
        index++;

        boardPanel.repaint();
    }

    // 上一步
    private void playPrev() {

        if (index <= 0)
        {
            return;
        }

        index--;//防止越界，回放上一步并不是撤销，而是从初始态重放 index 次

        // 重置到初始局面
        if (isclassical){model.setPiece1();}
        else {model.resetGame();}

        // 重放 index 之前的所有动作
        for (int i = 0; i < index; i++) {
            applyMove(moves.get(i));
        }

        boardPanel.repaint();
    }


    // 执行一步棋
    private void applyMove(String rec) {
        try {
            String[] parts = rec.split("->");
            String[] left = parts[0].split(",");
            String[] right = parts[1].split(",");

            int oldRowRec = Integer.parseInt(left[1].trim());
            int oldColRec = Integer.parseInt(left[2].trim());
            int newRowRec = Integer.parseInt(right[0].trim());
            int newColRec = Integer.parseInt(right[1].trim());

            // 关键：把记录坐标转换成模型坐标（10行：0..9）
            int oldRow = oldRowRec;
            int oldCol = oldColRec;
            int newRow = newRowRec;
            int newCol = newColRec;

            AbstractPiece p = model.getPieceAt(oldRow, oldCol);
            if (p != null) {
                model.forceMove(p, newRow, newCol);
            } else {
                // 强烈建议至少打印出来，避免静默失败
                System.out.println("Replay error: no piece at from=(" + oldRow + "," + oldCol + ") rec=" + rec);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}