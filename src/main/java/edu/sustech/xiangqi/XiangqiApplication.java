package edu.sustech.xiangqi;

import edu.sustech.xiangqi.frame.RootFrame;

import javax.swing.*;

public class XiangqiApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RootFrame rootFrame = new RootFrame();
//            GameFrame gameFrame = new GameFrame();
//            LoginFrame loginFrame = new LoginFrame();
        });
    }
}
