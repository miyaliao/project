package edu.sustech.xiangqi;

import edu.sustech.xiangqi.model.ChessBoardModel;
import edu.sustech.xiangqi.ui.ChessBoardPanel;
import edu.sustech.xiangqi.ui.PauseOverlay;

import javax.swing.*;
import java.io.File;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class XiangqiApplication {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainframe = new MainFrame();
//            GameFrame gameFrame = new GameFrame();
//            LoginFrame loginFrame = new LoginFrame();
        });
    }
}
