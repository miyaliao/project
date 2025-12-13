//package edu.sustech.xiangqi;
//
//import edu.sustech.xiangqi.Game.GameFrame;
//import edu.sustech.xiangqi.Game.VScomputer;
//import edu.sustech.xiangqi.ui.MenuButton;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class CompeFrame extends JFrame {
//    private MenuButton HotSeat;
//    private MenuButton VsComputer;
//    private MenuButton LimitTime;
//    private MenuButton Classical
//            ;
//    private CompeFrame compeFrame;
//    private VScomputer computerFrame;
//
//    private SettingsPanel settingsPanel;
//
//
//    public CompeFrame(){
//        setTitle("比赛");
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
//        HotSeat = new MenuButton("热座模式");
//        VsComputer = new MenuButton("人机对战");
//        LimitTime = new MenuButton("限时模式");
//        Classical = new MenuButton("残局模式");
//
//        Image img1 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\hotseat.png").getImage();
//        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\horse.png").getImage();
//        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\tutorial.jpg").getImage();
//        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\gear.png").getImage();
//        HotSeat.setBackgroundImage(img1);
//        VsComputer.setBackgroundImage(img2);
//        LimitTime.setBackgroundImage(img3);
//        Classical.setBackgroundImage(img4);
//
//
//        // =============== 事件处理 ===============
//
//        HotSeat.addActionListener(e ->
//        {compeFrame = new CompeFrame();
//            setVisible(false);});
//        VsComputer.addActionListener(e ->
//        {computerFrame = new VScomputer();
//            setVisible(false);
//        });
//        LimitTime.addActionListener(e -> {}); //todo:完善两个游戏模式
//        Classical.addActionListener(e -> {});
//
//
//        Font f = new Font("楷体", Font.BOLD, 32);
//        for (JButton b : new JButton[]{HotSeat, VsComputer, LimitTime, Classical}) {
//            b.setFont(f);
//            b.setForeground(Color.WHITE);
////            b.setPreferredSize(btnSize);
//            b.setHorizontalAlignment(SwingConstants.CENTER);   // 水平左
//            b.setVerticalAlignment(SwingConstants.BOTTOM);   // 垂直底
//            // 可选：设置文字与按钮边框的内边距（避免文字贴边，更美观）
//            b.setMargin(new Insets(5, 5, 10, 5)); // 上、左、下、右内边距各5像素
//        }
//
//        buttonPanel.add(HotSeat);
//        buttonPanel.add(VsComputer);
//        buttonPanel.add(LimitTime);
//        buttonPanel.add(Classical);
//
//        bgPanel.add(buttonPanel);
//        setContentPane(bgPanel);
//        setVisible(true);
//    }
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
//}
//
