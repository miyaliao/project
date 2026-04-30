package xiangqi.ui;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingConstants;

public class RulesImageDialog extends JDialog {

    public RulesImageDialog(JFrame owner) {
        super(owner, "象棋行棋规则", false);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(1800, 1200);
        setLocationRelativeTo(owner);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // ===== 顶部标题 + 关闭按钮 =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel titleLabel = new JLabel();
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 26f));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        header.add(titleLabel, BorderLayout.CENTER);



        header.add(titleLabel, BorderLayout.WEST);

        // ===== 中间：长图片 + 滚动条 =====
        JLabel imageLabel = new JLabel();
        try {
            // 方式1：从文件系统加载
//            BufferedImage img = new BufferedImage("C:\\Users\\86181\\Desktop\\projects\\src\\main\\resources\\images\\rules_long.png");
            BufferedImage img = ImageIO.read(new File("src/main/resources/images/rules_long.png"));
            // 如果你是放在工程同级目录，用 new File("rules_long.png") 去读也可以
            imageLabel.setIcon(new ImageIcon(img) );
        } catch (IOException | IllegalArgumentException ex) {
            imageLabel.setText("图片加载失败：" + ex.getMessage());
        }

        JScrollPane scrollPane = new JScrollPane(
                imageLabel,
                ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
                ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED
        );

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

}
