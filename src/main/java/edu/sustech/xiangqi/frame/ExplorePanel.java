package edu.sustech.xiangqi.frame;

import edu.sustech.xiangqi.ui.MenuButton;
import edu.sustech.xiangqi.ui.PauseOverlay2;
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

        Classical  = new MenuButton("经典棋局");
        tutorial   = new MenuButton("象棋教程");
        setting    = new MenuButton("设置");

        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\img.png").getImage();
        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\tutorial.jpg").getImage();
        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\gear.png").getImage();
        Classical.setBackgroundImage(img2);
        tutorial.setBackgroundImage(img3);
        setting.setBackgroundImage(img4);

        // 事件
        Classical.addActionListener(e -> {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(Classical);

            JDialog dialog = new JDialog(frame, "经典棋局", true);
            dialog.setUndecorated(true);
            dialog.setSize(frame.getSize());
            dialog.setLocationRelativeTo(frame);

            PauseOverlay2 overlay = new PauseOverlay2(dialog); // 传 dialog
            dialog.setContentPane(overlay);

            dialog.setVisible(true);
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
        for (JButton b : new JButton[]{ Classical, tutorial, setting}) {
            b.setFont(f);
            b.setForeground(Color.WHITE);
            b.setHorizontalAlignment(SwingConstants.CENTER);
            b.setVerticalAlignment(SwingConstants.BOTTOM);
            b.setMargin(new Insets(5, 5, 10, 5));
        }

        buttonPanel.add(Classical);
        buttonPanel.add(tutorial);
        buttonPanel.add(setting);

        add(buttonPanel);
    }
}
