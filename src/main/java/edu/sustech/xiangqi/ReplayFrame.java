package edu.sustech.xiangqi;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.function.IntConsumer;

public class ReplayFrame extends JFrame {

    private IntConsumer onSlotClick; // 点击槽位后的回调

    public ReplayFrame(JFrame parent, String username, String filename) {
        // 直接设置当前窗口，不要 new JFrame()
        this.setTitle("存档/读档");
        this.setSize(1920, 1180);
        this.setLayout(null);
        this.setLocationRelativeTo(parent);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setResizable(false);

        // 背景
        int w = 1920, h = 1180;
        ImageIcon rawIcon = new ImageIcon("src/main/resources/images/save-and-load/档案图片.png");
        Image scaledImg = rawIcon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        JLabel bg = new JLabel(new ImageIcon(scaledImg));
        bg.setBounds(0, 0, w, h);
        bg.setLayout(null);
        this.setContentPane(bg);

        // 按钮图标
        ImageIcon replayIconRaw = new ImageIcon(filename);
        Image replayImgScaled = replayIconRaw.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon replayIcon = new ImageIcon(replayImgScaled);

        // 六个槽位按钮位置
        int[][] pos = {
                {420, 400}, {1165, 400},
                {420, 630}, {1165, 630},
                {420, 855}, {1165, 855}
        };

        for (int i = 1; i <= 6; i++) {
            final int slot = i;

            int btnX = pos[i - 1][0];
            int btnY = pos[i - 1][1];

            // 缩略图
            int thumbW = 300, thumbH = 180;
            int thumbX = btnX - 199;
            int thumbY = btnY - 80;

            JLabel thumb = new JLabel();
            thumb.setBounds(thumbX, thumbY, thumbW, thumbH);
            bg.add(thumb);

            // 加载缩略图
            File imageFile = new File("saves/" + username + "_slot" + slot + ".png");
            if (imageFile.exists()) {
                ImageIcon rawShot = new ImageIcon(imageFile.getAbsolutePath());
                Image scaled = rawShot.getImage().getScaledInstance(thumbW, thumbH, Image.SCALE_SMOOTH);
                thumb.setIcon(new ImageIcon(scaled));
            }

            // 显示时间
            File savFile = new File("saves/" + username + "_slot" + slot + ".sav");
            if (savFile.exists()) {
                try (java.util.Scanner in = new java.util.Scanner(savFile)) {
                    String firstLine = in.nextLine();
                    if (firstLine.startsWith("TIME")) {
                        String time = firstLine.split(",")[1];
                        JLabel timeLabel = new JLabel("时间：" + time);
                        timeLabel.setForeground(Color.DARK_GRAY);
                        timeLabel.setFont(new Font("楷体", Font.PLAIN, 20));
                        timeLabel.setBounds(btnX + 190, btnY - 10, 300, 30);
                        bg.add(timeLabel);
                    }
                } catch (Exception ignored) { }
            }


            // 槽位按钮（每个按钮绑定自己的 slot）
            JButton btn = new JButton(replayIcon);
            btn.setBorderPainted(false);
            btn.setContentAreaFilled(false);
            btn.setFocusPainted(false);
            btn.setOpaque(false);
            btn.setBounds(btnX + 80, btnY, 120, 120);

            btn.addActionListener(e -> {
                if (onSlotClick != null) {
                    onSlotClick.accept(slot);
                }
            });

            bg.add(btn);
        }
    }

    public void setOnSlotClick(IntConsumer onSlotClick) {
        this.onSlotClick = onSlotClick;
    }
}

