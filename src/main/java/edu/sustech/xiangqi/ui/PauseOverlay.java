package edu.sustech.xiangqi.ui;

import javax.swing.*;
import java.awt.*;

public class PauseOverlay extends JPanel {

    private Runnable onResume;
    private Runnable onRestart;   // 新增
    private final Runnable onQuit;
    private final Runnable onRegret;

    public PauseOverlay(Runnable onResume,
                        Runnable onRestart,
                        Runnable onQuit,
                        Runnable onRegret,
                        boolean blackIsAi) {
        this.onResume = onResume;
        this.onRestart = onRestart;
        this.onQuit = onQuit;
        this.onRegret = onRegret;
        setOpaque(false);
        setLayout(new BorderLayout()); // 用布局管理器
        initUI(blackIsAi);
    }

    private void initUI(boolean blackIsAi) {
        // 右侧的大黑框容器（类似截图里的那一块）
        JPanel rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        // 里面纵向排：标题 + 按钮网格
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setPreferredSize(new Dimension(800, 0)); // 宽度差不多就行

        // 标题
        JLabel title = new JLabel("游戏暂停", SwingConstants.CENTER);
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
        dialog.setLayout(new GridLayout(2, 2, 10, 10));


//        Dimension btnSize = new Dimension(60, 220); // 例如，宽220，高60

        MenuButton resumeBtn = new MenuButton("继续游戏");
        Image img = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\menuPicture\\continue.jpg").getImage();
        resumeBtn.setBackgroundImage(img);
        // 按钮事件
        resumeBtn.addActionListener(e -> {
            if (onResume != null) onResume.run();
        });


        MenuButton restartBtn = new MenuButton("重新开始");
        Image img3 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\menuPicture\\restart.png").getImage();
        restartBtn.setBackgroundImage(img3);
        // 关键：重新开始按钮的事件
        restartBtn.addActionListener(e -> {
            if (onRestart != null) onRestart.run();
        });

        MenuButton quitBtn = new MenuButton("返回主菜单");
        Image img4 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\menuPicture\\return.jpg").getImage();
        quitBtn.setBackgroundImage(img4);
        quitBtn.addActionListener(e -> {
            if (onQuit != null) onQuit.run();
        });

        MenuButton regret;
        if (!blackIsAi){
            regret = new MenuButton("悔棋");
            Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\menuPicture\\regret.jpg").getImage();
            regret.setBackgroundImage(img2);
            regret.addActionListener(e -> {
                if (onRegret != null) onRegret.run();
            });}
        else {
            regret = new MenuButton("认输");
            Image img2 = new ImageIcon("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\menuPicture\\regret.jpg").getImage();
            regret.setBackgroundImage(img2);
            regret.addActionListener(e -> {
                if (onRegret != null) onRegret.run();
            });
        }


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

//        dialog.add(title);
        dialog.add(resumeBtn);
        dialog.add(restartBtn);
        dialog.add(quitBtn);
        dialog.add(regret);

        // 组装在 rightPanel
        rightPanel.add(title);
        rightPanel.add(dialog);

        // 把右侧容器加到 EAST，这样整块就贴在界面的右边
        add(rightPanel, BorderLayout.EAST);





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