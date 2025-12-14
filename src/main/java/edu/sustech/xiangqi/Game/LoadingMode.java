package edu.sustech.xiangqi.Game;

import edu.sustech.xiangqi.ReplayFrame;
import edu.sustech.xiangqi.SaveRepo;
import edu.sustech.xiangqi.frame.CompePanel;
import edu.sustech.xiangqi.model.ChessBoardModel;
import edu.sustech.xiangqi.ui.Huifang;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class LoadingMode extends GameFrame{
    private String username;

    public LoadingMode(String username){
        super(new CompePanel());
        this.username = username;
        JButton saveMenuButton = new JButton("存档");
        saveMenuButton.setBounds(1300, 380, 120, 50);
        saveMenuButton.setFont(new Font("楷体", Font.BOLD, 22));
        bgpanel.add(saveMenuButton);

        saveMenuButton.addActionListener(e -> {
            openSaveMenuFrame(this, model, username);// currentUser改为username
        });

        JButton loadButton = new JButton("读档");
        loadButton.setBounds(1300, 450, 120, 50);
        loadButton.setFont(new Font("楷体", Font.BOLD, 22));
        bgpanel.add(loadButton);

        loadButton.addActionListener(e -> {
            openLoadMenuFrame(this, model, username);
        });

        JButton replayBtn = new JButton("回放");
        replayBtn.setBounds(1300, 520, 120, 50);
        replayBtn.setFont(new Font("楷体", Font.BOLD, 22));
        bgpanel.add(replayBtn);

        replayBtn.addActionListener(e -> {
            openReplayMenuFrame(this, username);
        });
        // 打开回放窗口
    }



    @Override
    protected void solveRegret() {
        model.undo(model.isRedTurn());
        boardPanel.repaint();
        super.updatestatusLabel();
        hidePauseMenu();
        updateActive(model.isRedTurn());
        remainTags();
    }

    @Override
    public void onMoveSuccess() {
        updatestatusLabel();
        updateLastThreeTags();
        ChessBoardModel.GameState state = model.showGameState();
        if (state != ChessBoardModel.GameState.ONGOING){
            endGame();
            restartButton.setVisible(true);
        }
    }



    private void openSaveMenuFrame(JFrame parent, ChessBoardModel model, String username) {
        ReplayFrame saveFrame = new ReplayFrame(parent, username, "src/main/resources/images/save-and-load/存.png");

        saveFrame.setOnSlotClick(slot -> {
            int c = JOptionPane.showConfirmDialog(
                    saveFrame,
                    "是否覆盖存档槽位 " + slot + "？",
                    "确认",
                    JOptionPane.OK_CANCEL_OPTION
            );
            if (c != JOptionPane.OK_OPTION) {
                return; // 不存
            }

            SaveRepo repo = new SaveRepo();
            repo.saveToSlot(model, username, slot);
            saveBoardScreenshot(slot);

            JOptionPane.showMessageDialog(saveFrame, "存档成功！");
            saveFrame.dispose();
        });

        saveFrame.setVisible(true);
        System.out.println("ReplayFrame 创建成功");
    }

    //周：截图相关
    private void saveBoardScreenshot(int slot)
    {
        try{
            //  截图整个 GameFrame（包括背景
            int w = this.getWidth();
            int h = this.getHeight();

            BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = img.createGraphics();

            //把整个窗口画到图片上
            this.paint(g2);
            g2.dispose();

            //保存文件username_slotX.png
            File outFile = new File("saves/" + this.username + "_slot" + slot + ".png");
            javax.imageio.ImageIO.write(img, "png", outFile);

            System.out.println("完整界面截图已保存：" + outFile.getAbsolutePath());

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    //周：读档
    private void openLoadMenuFrame(JFrame parent, ChessBoardModel model, String username) {
        ReplayFrame loadFrame = new ReplayFrame(parent, username, "src/main/resources/images/save-and-load/读.png");

        loadFrame.setOnSlotClick(slot -> {
            int choice = JOptionPane.showConfirmDialog(
                    loadFrame,
                    "读取前要保存当前进度吗？",
                    "读取确认",
                    JOptionPane.YES_NO_CANCEL_OPTION
            );

            if (choice == JOptionPane.CANCEL_OPTION) {
                return;
            }

            if (choice == JOptionPane.YES_OPTION) {
                loadFrame.dispose();
                openSaveMenuFrame(parent, model, username);
                return;
            }

            // NO：直接读取用户点的那个槽位 slot
            if (choice == JOptionPane.NO_OPTION) {
                boolean ok = loadSlot(model, username, slot);
                if (ok) {
                    loadFrame.dispose();
                    JOptionPane.showMessageDialog(parent, "读档成功！");
                }
            }
        });

        loadFrame.setVisible(true);
    }

    //周：回放界面
    private void openReplayMenuFrame(JFrame parent, String username) {
        ReplayFrame replayFrame = new ReplayFrame(parent, username, "src/main/resources/images/save-and-load/回放.png");

        replayFrame.setOnSlotClick(slot -> {
            File movesFile = new File("saves/" + username + "_slot" + slot + ".moves");

            if (!movesFile.exists()) {
                JOptionPane.showMessageDialog(replayFrame, "该槽位还没有回放记录！");
                return;
            }
            new Huifang(movesFile,false);
            replayFrame.dispose();
        });

        replayFrame.setVisible(true);
    }


//周：读档检查

    private boolean loadSlot(ChessBoardModel model, String username, int slot){
        File file = new File("saves/" + username + "_slot" + slot + ".sav");

        if(!file.exists()){
            JOptionPane.showMessageDialog(this, "此槽位没有存档！");
            return false;
        }

        boolean ok = model.loadFromFile(file);   //  返回是否成功

        if(!ok){
            JOptionPane.showMessageDialog(this, "存档已损坏，无法读取！");
            return false;
        }

        boardPanel.repaint();

        return true;   // ★成功
    }

    public static void main(String[] args) {
        LoadingMode lm = new LoadingMode("6");
    }

}
