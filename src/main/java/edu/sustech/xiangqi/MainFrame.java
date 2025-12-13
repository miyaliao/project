//package edu.sustech.xiangqi;
//
//import edu.sustech.xiangqi.Game.GameFrame;
//import edu.sustech.xiangqi.ui.MenuButton;
//import edu.sustech.xiangqi.ui.RulesImageDialog;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class MainFrame extends JFrame {
//    private MenuButton Competition;
//    private MenuButton Classical;
//    private MenuButton tutorial;
//    private MenuButton setting;
//
//    private SettingsPanel settingsPanel;
//
//
//    public MainFrame(){
//        setTitle("中国象棋 - 主界面");
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(1500, 950);
//        setLocationRelativeTo(null); // 居中
//
//        // =============== 底层背景：图片 or 动态 GIF ===============
//        // 这里用图片举例，你可以换成 GIF（动态图片）：
//        // new ImageIcon("background.gif")
//        ImageIcon bgIcon = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\bg.png"); // 换成你的图片路径
//        BackgroundPanel bgPanel = new BackgroundPanel(null);
//        bgPanel.setLayout(new GridBagLayout()); // 用来把按钮组居中
//
//        // =============== 四个按钮区域 ===============
//        JPanel buttonPanel = new JPanel();
//        buttonPanel.setOpaque(false); // 透明，让背景能透出来
//        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
//        buttonPanel.setLayout(new GridLayout(1, 4, 50, 20)); // 四行按钮，间隔 20 像素
//        buttonPanel.setPreferredSize(new Dimension(1200, 500));
//
//        Competition = new MenuButton("比赛");
//        Classical = new MenuButton("经典棋局");
//        tutorial = new MenuButton("象棋教程");
//        setting = new MenuButton("设置");
//
//        Image img1 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\hotseat.png").getImage();
//        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\horse.png").getImage();
//        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\tutorial.jpg").getImage();
//        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\gear.png").getImage();
//        Competition.setBackgroundImage(img1);
//        Classical.setBackgroundImage(img2);
//        tutorial.setBackgroundImage(img3);
//        setting.setBackgroundImage(img4);
//
//
//        // =============== 事件处理 ===============
//
//        Competition.addActionListener(e ->
//        {CompeFrame compeFrame = new CompeFrame();
//            setVisible(false);});
////        VsComputer.addActionListener(e ->
////        {gameFrame = new GameFrame(true,this);
////            setVisible(false);
////        });
//        tutorial.addActionListener(e -> tutorial());
//        setting.addActionListener(e -> setting());
//
//
//        Font f = new Font("楷体", Font.BOLD, 32);
//        for (JButton b : new JButton[]{Competition, Classical, tutorial, setting}) {
//            b.setFont(f);
//            b.setForeground(Color.WHITE);
////            b.setPreferredSize(btnSize);
//            b.setHorizontalAlignment(SwingConstants.CENTER);   // 水平左
//            b.setVerticalAlignment(SwingConstants.BOTTOM);   // 垂直底
//            // 可选：设置文字与按钮边框的内边距（避免文字贴边，更美观）
//            b.setMargin(new Insets(5, 5, 10, 5)); // 上、左、下、右内边距各5像素
//        }
//
//        buttonPanel.add(Competition);
//        buttonPanel.add(Classical);
//        buttonPanel.add(tutorial);
//        buttonPanel.add(setting);
//
//        bgPanel.add(buttonPanel);
//        setContentPane(bgPanel);
//        initSettingsPanel("231");
//        setVisible(true);
//    }
//
//
//    private void tutorial() {
//        RulesImageDialog dialog = new RulesImageDialog(this); // this 是你的 GameFrame(JFrame)
//        dialog.setVisible(true);  // 非模态，游戏继续运行
//    }
//
//    private void setting() {
//        JComponent glass = (JComponent) getGlassPane();
//        glass.setVisible(true);
//        settingsPanel.setVisible(true);
//    }
//
//    private void initSettingsPanel(String playerName) {
//        if (settingsPanel != null) return; // 只初始化一次
//
//        // 创建设置面板，用当前窗口大小来决定设置面板的大小（比如 60%）
//        Dimension frameSize = getSize();
//        int w = (int) (frameSize.width * 0.8);
//        int h = (int) (frameSize.height * 0.8);
//        settingsPanel = new SettingsPanel(playerName, new Dimension(w, h));
//
//        // 使用 glassPane 做遮罩层
//        JComponent glass = (JComponent) getGlassPane();
//        glass.setVisible(false);          // 默认不显示
//        glass.setLayout(new GridBagLayout());
//        glass.setOpaque(false);           // 玻璃本身透明，只显示里面的 contents
//
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.gridx = 0;
//        gbc.gridy = 0;
//        glass.add(settingsPanel, gbc);    // 居中
//    }
//
//    // =============== 背景面板 ===============
//    static class BackgroundPanel extends JPanel {
//        private final Image backgroundImage;
//
//        public BackgroundPanel(Image backgroundImage) {
//            this.backgroundImage = backgroundImage;
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            if (backgroundImage != null) {
//                // 拉伸铺满窗口
//                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
//            }
//        }
//    }
//
//    }

