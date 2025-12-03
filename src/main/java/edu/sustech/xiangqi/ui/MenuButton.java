package edu.sustech.xiangqi.ui;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class MenuButton extends JButton {

    private Image backgroundImage;   // 可选背景图
    public MenuButton(String text) {
        super(text);
        setContentAreaFilled(false);  // 不用默认背景
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setFont(new Font("楷体", Font.PLAIN, 20));
        setForeground(new Color(40, 40, 40));
    }

    /** 设置背景图片（可选） */
    public void setBackgroundImage(Image img) {
        this.backgroundImage = img;
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(280, 100); // 你可以按需求调整大小
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        int w = getWidth();
        int h = getHeight();
        int arc = 25;

        // 1. 画背景图片（如果设置了）
        if (backgroundImage != null) {
            g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, arc, arc));
            g2.drawImage(backgroundImage, 0, 0, w, h, this);
            g2.setClip(null);
        }

//         2. 填充浅灰色背景（稍微透明一点，显得柔和）
        g2.setColor(new Color(0, 0, 0, 120));

        g2.fillRoundRect(0,0,
                getWidth(),
                getHeight(),
                20, 20);


        // 4. 鼠标悬停/按下的轻微高亮
        if (getModel().isRollover()) {
            g2.setColor(new Color(255, 255, 255, 80));
            g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
        }
        if (getModel().isPressed()) {
            g2.setColor(new Color(0, 0, 0, 40));
            g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
        }

        g2.dispose();

        // 5. 最后画文字（支持 HTML 富文本）
        super.paintComponent(g);
    }

}