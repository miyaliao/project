package edu.sustech.xiangqi.ui;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PauseOverlay2 extends JPanel {

    private final JDialog owner;

    public PauseOverlay2(JDialog owner) {
        this.owner = owner;
        setOpaque(false);
        setLayout(new BorderLayout()); // 用布局管理器
        initUI();
    }

    private void initUI() {
        // 右侧的大黑框容器（类似截图里的那一块）
        JPanel rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        // 里面纵向排：标题 + 按钮网格
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setPreferredSize(new Dimension(800, 0)); // 宽度差不多就行

        // 标题
        JLabel title = new JLabel("经典棋局", SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("楷体", Font.BOLD, 28));
        title.setForeground(Color.WHITE);   // 白字
        title.setBorder(BorderFactory.createEmptyBorder(30, 100, 20, 100));
        title.setOpaque(true);
        title.setBackground(new Color(0, 0, 0, 180));

        // 中间的对话框 Panel
        JPanel dialog = new JPanel();
        dialog.setOpaque(false);
        dialog.setPreferredSize(new Dimension(600,500));
        dialog.setBorder(BorderFactory.createEmptyBorder(60, 40, 200, 40));
        dialog.setLayout(new GridLayout(1, 4, 10, 10));

        MenuButton resumeBtn = new MenuButton("马跳潭溪");
        Image img = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Classical\\01.png").getImage();
        resumeBtn.setBackgroundImage(img);
        // 按钮事件
        resumeBtn.addActionListener(e -> {
//            File movesFile = new File("saves/" + username + "_slot" + slot + ".moves");
        });

        MenuButton restartBtn = new MenuButton("五虎靠山");
        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Classical\\02.png").getImage();
        restartBtn.setBackgroundImage(img3);
        restartBtn.addActionListener(e -> {
            // 关闭当前模态对话框（否则新 JFrame 可能被挡在后面）
            java.awt.Window w = SwingUtilities.getWindowAncestor(restartBtn);
            if (w != null) w.dispose();

            File movesFile = new File("saves/555_slot1.moves");
            new Huifang(movesFile,true); // 你构造器里已经 setVisible(true)
        });

        MenuButton quitBtn = new MenuButton("赤壁鏖战");
        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Classical\\03.png").getImage();
        quitBtn.setBackgroundImage(img4);
        quitBtn.addActionListener(e -> {

        });

        MenuButton regret = new MenuButton("明皇遊宫");
        Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\Classical\\04.png").getImage();
        regret.setBackgroundImage(img2);
        regret.addActionListener(e -> {

        });


        Font f = new Font("楷体", Font.BOLD, 32);
        for (JButton b : new JButton[]{resumeBtn, restartBtn, quitBtn, regret}) {
            b.setFont(f);
            b.setForeground(Color.WHITE);
//            b.setPreferredSize(btnSize);
            b.setHorizontalAlignment(SwingConstants.LEFT);   // 水平左
            b.setVerticalAlignment(SwingConstants.BOTTOM);   // 垂直底
            // 可选：设置文字与按钮边框的内边距（避免文字贴边，更美观）
            b.setMargin(new Insets(5, 5, 5, 5)); // 上、左、下、右内边距各5像素
        }


        JButton closeBtn = new JButton("退出");
        closeBtn.setFont(new Font("楷体", Font.BOLD, 28));
        closeBtn.addActionListener(e -> owner.dispose()); // 关闭对话框
        closeBtn.setHorizontalAlignment(SwingConstants.CENTER);

//        dialog.add(title);
        dialog.add(resumeBtn);
        dialog.add(restartBtn);
        dialog.add(quitBtn);
        dialog.add(regret);

        // 组装在 rightPanel
        rightPanel.add(title);
        rightPanel.add(dialog);
        rightPanel.add(closeBtn);

        // 把右侧容器加到 EAST，这样整块就贴在界面的右边
        add(rightPanel, BorderLayout.CENTER);

//        restartBtn.addActionListener(e -> );
//         restartBtn, quitBtn：在外面 new PauseOverlay 的时候，
//         也可以通过 set 方法或构造参数把逻辑传进来
    }


    @Override
    protected void paintComponent(Graphics g) {
        // 先调用 super（习惯好一点）
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(0, 0, 0, 160));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}