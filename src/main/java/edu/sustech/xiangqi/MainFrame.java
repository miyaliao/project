package edu.sustech.xiangqi;

import edu.sustech.xiangqi.ui.MenuButton;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    private MenuButton HotSeat;
    private MenuButton VsComputer;
    private MenuButton tutorial;
    private MenuButton setting;
    private GameFrame gameFrame;

    public MainFrame(){
        setTitle("中国象棋 - 主界面");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1500, 950);
        setLocationRelativeTo(null); // 居中

        // =============== 底层背景：图片 or 动态 GIF ===============
        // 这里用图片举例，你可以换成 GIF（动态图片）：
        // new ImageIcon("background.gif")
        ImageIcon bgIcon = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\cupcakes-with-flowers-wood.jpg"); // 换成你的图片路径
        BackgroundPanel bgPanel = new BackgroundPanel(bgIcon.getImage());
        bgPanel.setLayout(new GridBagLayout()); // 用来把按钮组居中

        // =============== 四个按钮区域 ===============
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false); // 透明，让背景能透出来
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        buttonPanel.setLayout(new GridLayout(1, 4, 50, 20)); // 四行按钮，间隔 20 像素
        buttonPanel.setPreferredSize(new Dimension(1200, 500));

        HotSeat = new MenuButton("热座模式");
        VsComputer = new MenuButton("人机对战");
        tutorial = new MenuButton("象棋教程");
        setting = new MenuButton("设置");

        Image img1 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\menuPicture\\return.jpg").getImage();
        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\VSComputer.png").getImage();
        HotSeat.setBackgroundImage(img1);
        VsComputer.setBackgroundImage(img2);
        tutorial.setBackgroundImage(img1);
        setting.setBackgroundImage(img1);


        // =============== 事件处理 ===============

        HotSeat.addActionListener(e ->
        {gameFrame = new GameFrame(false, this);
            setVisible(false);});
        VsComputer.addActionListener(e ->
        {gameFrame = new GameFrame(true,this);
            setVisible(false);
        });
        tutorial.addActionListener(e -> tutorial());
        setting.addActionListener(e -> setting());


        Font f = new Font("楷体", Font.BOLD, 32);
        for (JButton b : new JButton[]{HotSeat, VsComputer, tutorial, setting}) {
            b.setFont(f);
            b.setForeground(Color.WHITE);
//            b.setPreferredSize(btnSize);
            b.setHorizontalAlignment(SwingConstants.CENTER);   // 水平左
            b.setVerticalAlignment(SwingConstants.BOTTOM);   // 垂直底
            // 可选：设置文字与按钮边框的内边距（避免文字贴边，更美观）
            b.setMargin(new Insets(5, 5, 10, 5)); // 上、左、下、右内边距各5像素
        }

        buttonPanel.add(HotSeat);
        buttonPanel.add(VsComputer);
        buttonPanel.add(tutorial);
        buttonPanel.add(setting);

        bgPanel.add(buttonPanel);
        setContentPane(bgPanel);
        setVisible(true);
    }


    private void tutorial() {
        System.out.println("点击：设置");
        // TODO: 弹出设置窗口，比如音效开关、难度选择等
        // new SettingsDialog(this).setVisible(true);
    }

    private void setting() {
        System.out.println("点击：退出游戏");
        System.exit(0);
    }



    // =============== 背景面板 ===============
    static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(Image backgroundImage) {
            this.backgroundImage = backgroundImage;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // 拉伸铺满窗口
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // =============== main 测试 ===============
    public static void main(String[] args) {
        // 为了好看一点的 UI
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
        });
    }
    }

