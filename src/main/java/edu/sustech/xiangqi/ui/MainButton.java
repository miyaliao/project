package edu.sustech.xiangqi.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class MainButton extends JButton{

    private Image backgroundImage;   // 可选背景图
    public MainButton(String text) {
        super(text);
        setContentAreaFilled(false);  // 不用默认背景
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setFont(new Font("楷体", Font.PLAIN, 20));
        setForeground(new Color(40, 40, 40));
    }
    /**
     * 创建一个带白色边框的菜单按钮
     */
    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("微软雅黑", Font.BOLD, 22));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);   // 去掉默认背景填充
        btn.setOpaque(false);

        // 白色圆角边框
        btn.setBorder(new LineBorder(Color.WHITE, 2, true));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // 让按钮里面有点内边距
        btn.setMargin(new Insets(10, 20, 10, 20));

        return btn;
    }

}
