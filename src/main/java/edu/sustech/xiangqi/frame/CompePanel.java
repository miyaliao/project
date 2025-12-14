// 新建一个面板类，不再继承 JFrame
package edu.sustech.xiangqi.frame;

import edu.sustech.xiangqi.Game.HotSeatFrame;
import edu.sustech.xiangqi.Game.LimitGame;
import edu.sustech.xiangqi.Game.VScomputer;
import edu.sustech.xiangqi.LoginFrame;
import edu.sustech.xiangqi.ui.MenuButton;

import javax.swing.*;
import java.awt.*;

public class CompePanel extends JPanel {
    private MenuButton HotSeat;
    private MenuButton VsComputer;
    private MenuButton LimitTime;
    private MenuButton Classical;

    private VScomputer computerFrame;

    public CompePanel() {
        setOpaque(false);               // 让背景由外层去画
        setLayout(new GridBagLayout()); // 和原来 CompeFrame 一样的布局

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        buttonPanel.setLayout(new GridLayout(1, 4, 50, 20));
        buttonPanel.setPreferredSize(new Dimension(1200, 500));

        HotSeat = new MenuButton("热座模式");
        VsComputer = new MenuButton("人机对战");
        LimitTime = new MenuButton("限时模式");
        Classical = new MenuButton("存档模式");

        Image img1 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\hotseat.png").getImage();
        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\02.png").getImage();
        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\03.jpg").getImage();
        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\04.png").getImage();
        HotSeat.setBackgroundImage(img1);
        VsComputer.setBackgroundImage(img2);
        LimitTime.setBackgroundImage(img3);
        Classical.setBackgroundImage(img4);


        HotSeat.addActionListener(e -> {
            HotSeatFrame hotSeatFrame = new HotSeatFrame(this);
        });
        VsComputer.addActionListener(e -> {
            computerFrame = new VScomputer();
        });
        LimitTime.addActionListener(e -> {
            LimitGame limitGame = new LimitGame(this);
        });
        Classical.addActionListener(e -> {
            LoginFrame login = new LoginFrame();
        });

        Font f = new Font("楷体", Font.BOLD, 32);
        for (JButton b : new JButton[]{HotSeat, VsComputer, LimitTime, Classical}) {
            b.setFont(f);
            b.setForeground(Color.WHITE);
            b.setHorizontalAlignment(SwingConstants.CENTER);
            b.setVerticalAlignment(SwingConstants.BOTTOM);
            b.setMargin(new Insets(5, 5, 10, 5));
        }

        buttonPanel.add(HotSeat);
        buttonPanel.add(VsComputer);
        buttonPanel.add(LimitTime);
        buttonPanel.add(Classical);

        add(buttonPanel);  // 居中放在当前面板
    }
}
