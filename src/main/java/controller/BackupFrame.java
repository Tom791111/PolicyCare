package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class BackupFrame extends BaseMobileFrame {
    public BackupFrame() {
        super("PolicyCare Final Edition - 資料備份");
        backButton();
        title("資料備份");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JPanel c = card(30, 115, 330, 170);
        c.setLayout(null);
        JLabel t = UITheme.label("備份內容", Font.BOLD, 16);
        t.setBounds(18, 18, 260, 26); c.add(t);
        JTextArea msg = new JTextArea("將保單資料、照片路徑、保障分析、提醒設定與帳戶資料匯出成備份檔。");
        msg.setFont(UITheme.font(Font.PLAIN, 14));
        msg.setForeground(UITheme.MUTED);
        msg.setLineWrap(true);
        msg.setWrapStyleWord(true);
        msg.setEditable(false);
        msg.setOpaque(false);
        msg.setBounds(18, 58, 294, 80);
        c.add(msg);

        JButton backup = new PCButton("建立備份", PCButton.Type.PRIMARY);
        backup.setBounds(30, 320, 330, 50);
        content.add(backup);
        backup.addActionListener(e -> createBackup());

        JButton csv = new PCButton("匯出 CSV 報表", PCButton.Type.OUTLINE);
        csv.setBounds(30, 390, 330, 48);
        content.add(csv);
        csv.addActionListener(e -> createBackup());

        bottomNav("profile");
    }

    private void createBackup() {
        try {
            File f = new File("PolicyCare_Backup.txt");
            try (PrintWriter out = new PrintWriter(new FileWriter(f))) {
                out.println("PolicyCare Backup");
                out.println("Generated: " + LocalDateTime.now());
                out.println("保單資料、照片路徑、提醒設定、帳戶資料");
            }
            JOptionPane.showMessageDialog(this, "備份完成：" + f.getAbsolutePath());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "備份失敗：" + ex.getMessage());
        }
    }
}
