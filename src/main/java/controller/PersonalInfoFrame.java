package controller;

import component.PCButton;
import component.PCTextField;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PersonalInfoFrame extends BaseMobileFrame {
    public PersonalInfoFrame() {
        super("PolicyCare Final Edition - 個人資料");
        backButton();
        title("個人資料");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JLabel hint = UITheme.label("編輯姓名、生日、地址、手機與 Email", Font.PLAIN, 13);
        hint.setForeground(UITheme.MUTED);
        hint.setBounds(30, 82, 330, 24);
        content.add(hint);

        JTextField name = field("管理員", 120);
        JTextField birthday = field("1990-01-01", 180);
        JTextField address = field("新北市新店區", 240);
        JTextField phone = field("0912345678", 300);
        JTextField email = field("admin@policycare.com", 360);

        label("姓名", 30, 100, 320, 22);
        label("生日", 30, 160, 320, 22);
        label("地址", 30, 220, 320, 22);
        label("手機", 30, 280, 320, 22);
        label("Email", 30, 340, 320, 22);

        JButton save = new PCButton("儲存個人資料", PCButton.Type.PRIMARY);
        save.setBounds(30, 438, 330, 50);
        content.add(save);
        save.addActionListener(e -> {
            if (name.getText().trim().isEmpty() || email.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "姓名與 Email 不可空白");
                return;
            }
            JOptionPane.showMessageDialog(this, "個人資料已儲存\n" + name.getText() + " / " + email.getText());
        });

        bottomNav("profile");
    }

    private JTextField field(String value, int y) {
        JTextField f = new PCTextField("");
        f.setText(value);
        f.setBounds(30, y, 330, 44);
        content.add(f);
        return f;
    }
}
