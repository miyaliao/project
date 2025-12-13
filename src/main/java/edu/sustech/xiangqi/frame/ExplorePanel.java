package edu.sustech.xiangqi.frame;

import edu.sustech.xiangqi.ui.MenuButton;
import edu.sustech.xiangqi.ui.RulesImageDialog;

import javax.swing.*;
import java.awt.*;

public class ExplorePanel extends JPanel {
    private MenuButton Competition;
    private MenuButton Classical;
    private MenuButton tutorial;
    private MenuButton setting;

    private SettingsPanel settingsPanel;
    private JFrame ownerFrame;   // 为了弹出对话框/设置

    public ExplorePanel(JFrame ownerFrame, SettingsPanel settingsPanel) {
        this.ownerFrame = ownerFrame;
        this.settingsPanel = settingsPanel;

        setOpaque(false);
        setLayout(new GridBagLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        buttonPanel.setLayout(new GridLayout(1, 4, 50, 20));
        buttonPanel.setPreferredSize(new Dimension(1000, 500));

        Competition = new MenuButton("比赛");
        Classical  = new MenuButton("经典棋局");
        tutorial   = new MenuButton("象棋教程");
        setting    = new MenuButton("设置");

        Image img1 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\hotseat.png").getImage();
        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\horse.png").getImage();
        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\tutorial.jpg").getImage();
        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\gear.png").getImage();
        Competition.setBackgroundImage(img1);
        Classical.setBackgroundImage(img2);
        tutorial.setBackgroundImage(img3);
        setting.setBackgroundImage(img4);

        // 事件
        Competition.addActionListener(e -> {
            // 这里你可以：切换到“游玩”页（下面 RootFrame 会写）
            // 也可以打开某个新窗口，看你设计
        });
        tutorial.addActionListener(e -> {
            RulesImageDialog dialog = new RulesImageDialog(ownerFrame);
            dialog.setVisible(true);
        });
        setting.addActionListener(e -> {
            JComponent glass = (JComponent) ownerFrame.getGlassPane();
            glass.setVisible(true);
            settingsPanel.setVisible(true);
            RootFrame.contentPanel.setVisible(false);
        });

        Font f = new Font("楷体", Font.BOLD, 32);
        for (JButton b : new JButton[]{Competition, Classical, tutorial, setting}) {
            b.setFont(f);
            b.setForeground(Color.WHITE);
            b.setHorizontalAlignment(SwingConstants.CENTER);
            b.setVerticalAlignment(SwingConstants.BOTTOM);
            b.setMargin(new Insets(5, 5, 10, 5));
        }

//        buttonPanel.add(Competition);
        buttonPanel.add(Classical);
        buttonPanel.add(tutorial);
        buttonPanel.add(setting);

        add(buttonPanel);
    }
}
