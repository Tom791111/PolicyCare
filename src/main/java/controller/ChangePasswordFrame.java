package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordFrame extends BaseMobileFrame {
    public ChangePasswordFrame() {
        super("PolicyCare Final Edition - 變更密碼");
        backButton();
        title("變更密碼");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JLabel hint = UITheme.label("請輸入目前密碼與新密碼", Font.PLAIN, 13);
        hint.setForeground(UITheme.MUTED);
        hint.setBounds(30, 82, 330, 24);
        content.add(hint);

        label("目前密碼", 30, 120, 320, 22);
        JPasswordField oldPwd = pass(142);
        label("新密碼", 30, 206, 320, 22);
        JPasswordField newPwd = pass(228);
        label("確認新密碼", 30, 292, 320, 22);
        JPasswordField confirm = pass(314);

        JButton save = new PCButton("更新密碼", PCButton.Type.PRIMARY);
        save.setBounds(30, 395, 330, 50);
        content.add(save);
        save.addActionListener(e -> {
            String n = new String(newPwd.getPassword());
            String c = new String(confirm.getPassword());
            if (new String(oldPwd.getPassword()).trim().isEmpty()) { JOptionPane.showMessageDialog(this, "請輸入目前密碼"); return; }
            if (n.length() < 4) { JOptionPane.showMessageDialog(this, "新密碼至少 4 碼"); return; }
            if (!n.equals(c)) { JOptionPane.showMessageDialog(this, "兩次輸入的新密碼不同"); return; }
            JOptionPane.showMessageDialog(this, "密碼已更新，請重新登入");
            dispose();
        });

        bottomNav("profile");
    }

    private JPasswordField pass(int y) {
        JPasswordField f = new JPasswordField();
        f.setFont(UITheme.font(Font.PLAIN, 14));
        f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UITheme.LINE), BorderFactory.createEmptyBorder(0, 12, 0, 12)));
        f.setBounds(30, y, 330, 44);
        content.add(f);
        return f;
    }
}
