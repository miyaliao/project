package edu.sustech.xiangqi.frame;

import edu.sustech.xiangqi.audio.MusicManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class RootFrame extends JFrame {

    private CardLayout cardLayout;
    protected static JPanel contentPanel;

    public RootFrame() {
        setTitle("中国象棋");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
                              @Override
                              public void windowClosing(WindowEvent e) {
                                  MusicManager.close();
                              }
        });
        setSize(1500, 950);
        setLocationRelativeTo(null);

        // 背景
        Image bgImg = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Mainpicture\\bg.png").getImage();
        BackgroundPanel bgPanel = new BackgroundPanel(bgImg);
        bgPanel.setLayout(new BorderLayout());

        // ========== 左侧窄导航栏 ==========
        JPanel navPanel = new JPanel();
        navPanel.setPreferredSize(new Dimension(100, 0)); // 很窄
        navPanel.setOpaque(false);
        navPanel.setLayout(new GridBagLayout());

// 1. 右侧加一条浅白色的细线作为边界  (top,left,bottom,right)
        navPanel.setBorder(BorderFactory.createMatteBorder(
                0, 0, 0, 1, new Color(255, 255, 255, 100))); // 120 是透明度，可自行调

// 2. 准备图标（设置大小）
        int iconW = 60, iconH = 60;
        ImageIcon rawPlay = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\1.jpg");
        ImageIcon rawExplore = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\2.jpg");

// 等比缩放到固定大小
        ImageIcon playIcon = new ImageIcon(
                rawPlay.getImage().getScaledInstance(iconW, iconH, Image.SCALE_SMOOTH));
        ImageIcon exploreIcon = new ImageIcon(
                rawExplore.getImage().getScaledInstance(iconW, iconH, Image.SCALE_SMOOTH));

// 3. 带文字的按钮：图标在上，文字在下
        JButton btnPlay = new JButton("游玩", playIcon);
        JButton btnExplore = new JButton("探索", exploreIcon);

// 图文位置
        for (JButton b : new JButton[]{btnPlay, btnExplore}) {
            b.setHorizontalTextPosition(SwingConstants.CENTER);   // 文字水平居中
            b.setVerticalTextPosition(SwingConstants.BOTTOM);      // 文字在图标下
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setContentAreaFilled(false);                         // 背景透明
            b.setForeground(Color.WHITE);                          // 文字颜色
            b.setFont(new Font("楷体", Font.PLAIN, 24));
        }

// 4. GridBagLayout 控制上下间距
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(30, 10, 30, 10); // 上下 30 像素间距
        gbc.anchor = GridBagConstraints.NORTH;

        gbc.gridy = 0;
        navPanel.add(btnPlay, gbc);

        gbc.gridy = 1;
        navPanel.add(btnExplore, gbc);


        // ========== 右侧内容区域：CardLayout ==========
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setOpaque(false); // 背景还是 bgPanel

        // 先初始化设置面板，供 ExplorePanel 使用
        initSettingsPanel();

        // 把两个“页面”装进 CardLayout
        CompePanel compePanel = new CompePanel();
        ExplorePanel explorePanel = new ExplorePanel(this, settingsPanel);

        contentPanel.add(compePanel, "游玩");
        contentPanel.add(explorePanel, "探索");

        // ========== 新增：创建带文字的父面板 ==========
// 1. 创建外层面板（承载文字 + contentPanel）
        JPanel contentWrapperPanel = new JPanel(new BorderLayout());
        contentWrapperPanel.setOpaque(false); // 透传 bgPanel 背景

// 2. 创建“中国象棋”文字标签
        JLabel titleLabel = new JLabel("中国象棋");
// 设置字体：楷体、加粗、大号（比如40号，可按需调整）
        titleLabel.setFont(new Font("楷体", Font.BOLD, 50));
// 设置文字颜色为白色
        titleLabel.setForeground(Color.WHITE);
// 给文字留边距（避免贴紧左上角，可选，比如左10px、上5px）
        titleLabel.setBorder(BorderFactory.createEmptyBorder(30, 25, 5, 0));

// 3. 把文字标签放在外层面板的 NORTH/WEST 区域（左上角）
        contentWrapperPanel.add(titleLabel, BorderLayout.NORTH);
// 或用 WEST 更靠左：contentWrapperPanel.add(titleLabel, BorderLayout.WEST);

// 4. 把 contentPanel 放在外层面板的 CENTER（文字下方/右侧）
        contentWrapperPanel.add(contentPanel, BorderLayout.CENTER);


        // 把两个区域加到背景 panel 上
        bgPanel.add(navPanel, BorderLayout.WEST);
        bgPanel.add(contentWrapperPanel, BorderLayout.CENTER);

        setContentPane(bgPanel);

        // 默认展示哪个
        cardLayout.show(contentPanel, "游玩");

        // ======= 导航按钮事件：切换卡片 =======
        btnPlay.addActionListener(e -> cardLayout.show(contentPanel, "游玩"));
        btnExplore.addActionListener(e -> cardLayout.show(contentPanel, "探索"));

        // 播放背景音乐
        MusicManager.playBgm("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\sounds\\bgm.wav");

        setVisible(true);
    }

    // ===== SettingsPanel 类似你 MainFrame 里的实现 =====
    private SettingsPanel settingsPanel;

    private void initSettingsPanel() {
        String playerName = "Player";  // 自己决定传什么
        Dimension frameSize = getSize();
        int w = (int) (frameSize.width * 0.7);
        int h = (int) (frameSize.height * 0.7);
        settingsPanel = new SettingsPanel(playerName, new Dimension(w, h));

        JComponent glass = (JComponent) getGlassPane();
        glass.setVisible(false);
        glass.setLayout(new GridBagLayout());
        glass.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        glass.add(settingsPanel, gbc);
    }

    // 和你之前的一样
    static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;
        public BackgroundPanel(Image backgroundImage) {
            this.backgroundImage = backgroundImage;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
            Graphics2D g2 = (Graphics2D) g.create(); // 创建新的 Graphics 副本，避免污染原对象
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f)); // 0.6是透明度（0~1，越小越透）
            g2.setColor(new Color(0, 0, 0, 200)); // 灰色 + Alpha通道（160是0~255的透明度）
            g2.fillRect(0, 0, getWidth(), getHeight()); // 绘制全屏罩子
            g2.dispose();
        }
    }
}

