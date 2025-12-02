package edu.sustech.xiangqi.ui;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {
    private Image bg;

    public BackgroundPanel(){
        bg = new ImageIcon(
                    getClass().getResource("/images/high-angle-shot-white-black-rocks-wooden-plate-wooden-surface.jpg")).getImage();
        setLayout(null);
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
    }

}
