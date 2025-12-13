package edu.sustech.xiangqi.frame;

import edu.sustech.xiangqi.audio.MusicManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;

public class SettingsPanel extends JPanel {

    private JLabel nameValueLabel;
    private JLabel envValueLabel;
    private JLabel envImageLabel;
    public static java.util.Map<String, ImageIcon> envImageMap = new java.util.HashMap<>();
    private static int envIndex = 0;
    private static final String[] envOptions = {"1", "2", "3", "4","5", "6", "7", "8","9"};

    private JSlider volumeSlider;

    public SettingsPanel(String name, Dimension preferredSize) {
        // 半透明白底
        setOpaque(true);
        setBackground(new Color(255, 255, 255, 160)); // 白色 + 透明度
        setPreferredSize(preferredSize);
        initEnvImages();//初始化map
        setLayout(new BorderLayout(20, 0)); // 左右两块，中间留 20 像素间

        Font rowFont = new Font("楷体",Font.PLAIN, 26);
        int rowHeight = 80;

        // ================= 左侧：文字和控件 =================
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        // 你可以给左边固定个宽度
        leftPanel.setPreferredSize(new Dimension(500, 500));

        // ===== 标题 =====
        JLabel titleLabel = new JLabel("设置");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 28f));
        titleLabel.setBorder(new EmptyBorder(0, 0, 10, 0));
        leftPanel.add(titleLabel);
        leftPanel.add(Box.createVerticalStrut(60));

        // ===== 行 1：玩家名称 =====
        JPanel nameRow = new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        nameRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        nameRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameRow.setOpaque(true);
        nameRow.setBackground(new Color(255, 255, 255, 200)); // 比 200 更接近纯白

        JLabel nameLabel = new JLabel("玩家名称：");
        nameLabel.setFont(rowFont);
        nameValueLabel = new JLabel(name);// 只读显示
        nameValueLabel.setFont(rowFont);
        nameValueLabel.setAlignmentX(CENTER_ALIGNMENT);
        nameValueLabel.setAlignmentY(CENTER_ALIGNMENT);

        nameRow.add(nameLabel);
        nameRow.add(nameValueLabel);
        leftPanel.add(nameRow);

        leftPanel.add(Box.createVerticalStrut(20));

// ===== 行 2：对局环境  < 文字 > =====
        JPanel envRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        envRow.setOpaque(true);
        envRow.setBackground(new Color(255, 255, 255, 200)); // 比 200 更接近纯白
        envRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        envRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        envRow.setAlignmentY(Component.CENTER_ALIGNMENT);

        JLabel envLabel = new JLabel("玩家头像：");
        envLabel.setFont(rowFont);
        envLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        envLabel.setAlignmentY(Component.CENTER_ALIGNMENT);

        JButton leftBtn = new JButton("<");
        JButton rightBtn = new JButton(">");

// 按钮的字体和大小
        leftBtn.setFont(rowFont);
        rightBtn.setFont(rowFont);
// leftBtn.setPreferredSize(new Dimension(50, 30));
// rightBtn.setPreferredSize(new Dimension(50, 30));

        envValueLabel = new JLabel(envOptions[envIndex], SwingConstants.CENTER);
        envValueLabel.setFont(rowFont);
        envValueLabel.setPreferredSize(new Dimension(120, 30));
        envValueLabel.setOpaque(true);


        leftBtn.addActionListener(e -> {
            envIndex = (envIndex - 1 + envOptions.length) % envOptions.length;
            envValueLabel.setText(envOptions[envIndex]);
            updateEnvImage();
        });

        rightBtn.addActionListener(e -> {
            envIndex = (envIndex + 1) % envOptions.length;
            envValueLabel.setText(envOptions[envIndex]);
            updateEnvImage();
        });

        envRow.add(envLabel);
        envRow.add(leftBtn);
        envRow.add(envValueLabel);
        envRow.add(rightBtn);

        leftPanel.add(envRow);
// 行间距也加在 leftPanel 上
        leftPanel.add(Box.createVerticalStrut(20));

        // ===== 行 3：音乐开启 =====

        JPanel musicRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        musicRow.setOpaque(true);
        musicRow.setBackground(new Color(255, 255, 255, 200)); // 比 200 更接近纯白
        musicRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 70));
        musicRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        musicRow.setAlignmentY(Component.CENTER_ALIGNMENT);

        JCheckBox musicCheck = new JCheckBox("背景音乐", true);
        musicCheck.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        musicCheck.setFont(rowFont);
        musicCheck.setHorizontalAlignment(SwingConstants.CENTER);
        musicCheck.addActionListener(e -> {
            if (musicCheck.isSelected()) {
                MusicManager.playBgm("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\sounds\\bgm.wav");
            } else {
                MusicManager.stopBgm();
            }
        });
        musicRow.add(musicCheck);
        leftPanel.add(musicRow);
// 行间距也加在 leftPanel 上
        leftPanel.add(Box.createVerticalStrut(20));

// ===== 行 4：音量大小（滑条）=====
        JPanel volumeRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        volumeRow.setOpaque(true);
        volumeRow.setBackground(new Color(255, 255, 255, 200)); // 比 200 更接近纯白
        volumeRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
        volumeRow.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel volumeLabel = new JLabel("音量大小：");
        volumeLabel.setFont(rowFont);

        volumeSlider = new JSlider(0, 100, 50);
        volumeSlider.setPreferredSize(new Dimension(300, 40));
        volumeSlider.setPaintTicks(true);
        volumeSlider.setMajorTickSpacing(25);
        volumeSlider.setPaintLabels(true);

        // 在构造 SettingsPanel 时，volumeSlider 创建完就加上：
        volumeSlider.addChangeListener(e -> {
            int value = volumeSlider.getValue(); // 0 ~ 100
            float db = sliderValueToDb(value);   // 映射成 dB
            MusicManager.setBgmVolume(db);
        });


        volumeRow.add(volumeLabel);
        volumeRow.add(volumeSlider);
        // 同样：全部加在 leftPanel 上
        leftPanel.add(volumeRow);
// 两行之间再加一点垂直间距
        leftPanel.add(Box.createVerticalStrut(40));

// ===== 行 4：关闭按钮 =====
        JButton closeButton = new JButton("关闭");
        closeButton.setFont(rowFont);
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.addActionListener(e -> {
            setVisible(false);
            JRootPane rootPane = SwingUtilities.getRootPane(this);
            RootFrame.contentPanel.setVisible(true);
        });
        leftPanel.add(closeButton);

        // 把左侧加到主 panel
        add(leftPanel, BorderLayout.WEST);

        // ================= 右侧：图片区 =================
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(true);
        envImageLabel = new JLabel();
        envImageLabel.setPreferredSize(new Dimension(400, 300)); // 这句比 setMinimumSize 更有效
        envImageLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        envImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        envImageLabel.setVerticalAlignment(SwingConstants.CENTER);
        rightPanel.add(envImageLabel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.CENTER);
        envImageLabel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateEnvImage();
            }
        });
        updateEnvImage();
    }

    // 将来如果需要拿到设置值，可以写 getter：
    public static String getSelectedEnvironment() {
        return envOptions[envIndex];
    }

    public int getVolume() {
        return volumeSlider.getValue();
    }

    private float sliderValueToDb(int sliderValue) {
        // 限制在 0~100 以内，保险一点
        sliderValue = Math.max(0, Math.min(100, sliderValue));

        float minDb = -60.0f;  // 静音附近
        float maxDb = 20.0f;    // 原始音量

        // 线性插值：0 => minDb, 100 => maxDb
        return minDb + (maxDb - minDb) * (sliderValue / 100.0f);
    }

    private void initEnvImages(){
        envImageMap.put("1",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\10.jpg"));
        envImageMap.put("2",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\11.jpg"));
        envImageMap.put("3",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\3.jpg"));
        envImageMap.put("4",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\12.jpg"));
        envImageMap.put("5",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\5.jpg"));
        envImageMap.put("6",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\6.jpg"));
        envImageMap.put("7",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\7.jpg"));
        envImageMap.put("8",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\8.jpg"));
        envImageMap.put("9",
                new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\1001\\9.jpg"));
    }

    private void updateEnvImage() {
        String env = envOptions[envIndex];
        ImageIcon icon = envImageMap.get(env);
        if (icon == null) {
            envImageLabel.setIcon(null);
            return;
        }

        // 先把旧图标清掉（其实不必须，但方便眼睛看效果）
        envImageLabel.setIcon(null);

        ImageIcon scaledIcon = scaleImageToLabel(icon, envImageLabel);
        envImageLabel.setIcon(scaledIcon);

        // 强制重绘一下
        envImageLabel.revalidate();
        envImageLabel.repaint();
    }


    private ImageIcon scaleImageToLabel(ImageIcon originalIcon, JLabel label) {
        int labelWidth = label.getWidth();
        int labelHeight = label.getHeight();

        // 布局刚刚结束时，getWidth/getHeight 可能还是 0，用 preferredSize 兜底
        if (labelWidth <= 0 || labelHeight <= 0) {
            Dimension pref = label.getPreferredSize();
            labelWidth = pref.width;
            labelHeight = pref.height;
        }
        if (labelWidth <= 0 || labelHeight <= 0) {
            // 实在拿不到大小，就先返回原图，至少不会黑
            return originalIcon;
        }

        int imgWidth = originalIcon.getIconWidth();
        int imgHeight = originalIcon.getIconHeight();

        if (imgWidth <= 0 || imgHeight <= 0) {
            return originalIcon;
        }

        // 为了填满 label，用最大缩放比例（cover）
        double scaleX = (double) labelWidth / imgWidth;
        double scaleY = (double) labelHeight / imgHeight;
        double scale = Math.max(scaleX, scaleY);

        int newWidth  = (int) Math.round(imgWidth * scale);
        int newHeight = (int) Math.round(imgHeight * scale);

        // 创建一张和 label 一样大的画布，带 alpha 通道
        BufferedImage out = new BufferedImage(labelWidth, labelHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = out.createGraphics();

        // 先把画布清空（全透明）
        g2d.setComposite(AlphaComposite.Clear);
        g2d.fillRect(0, 0, labelWidth, labelHeight);
        g2d.setComposite(AlphaComposite.SrcOver);

        // 抗锯齿 & 平滑缩放
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // 让图片居中绘制，多余部分被裁掉
        int x = (labelWidth  - newWidth)  / 2;
        int y = (labelHeight - newHeight) / 2;

        g2d.drawImage(originalIcon.getImage(), x, y, newWidth, newHeight, null);
        g2d.dispose();

        return new ImageIcon(out);
    }


}
