
package controller;

import javax.swing.*;
import java.awt.*;

public class PaymentReminderFrame extends BaseMobileFrame {
    public PaymentReminderFrame() {
        super("PolicyCare - PaymentReminder");
        title("PaymentReminder");
        JPanel main = card(24, 90, 342, 560);
        main.setLayout(null);
        JLabel icon = new JLabel("▣", SwingConstants.CENTER);
        icon.setFont(new Font("Dialog", Font.BOLD, 42));
        icon.setBounds(126, 40, 90, 70);
        main.add(icon);
        JLabel desc = new JLabel("PaymentReminder 功能頁", SwingConstants.CENTER);
        desc.setFont(new Font("Microsoft JhengHei", Font.BOLD, 18));
        desc.setBounds(20, 130, 302, 36);
        main.add(desc);
        JTextArea info = new JTextArea("此頁為 Final Edition 架構頁面，可接續 DAO / Service / MySQL 完成實際 CRUD 與統計功能。\n\n手機尺寸：390 x 844\nUI 風格：深藍、白底、圓角卡片、底部導覽。");
        info.setFont(new Font("Microsoft JhengHei", Font.PLAIN, 14));
        info.setLineWrap(true);
        info.setWrapStyleWord(true);
        info.setEditable(false);
        info.setOpaque(false);
        info.setBounds(28, 185, 286, 150);
        main.add(info);
        JButton back = new JButton("返回首頁");
        back.setBounds(28, 470, 286, 44);
        main.add(back);
        back.addActionListener(e -> dispose());
    }
}
