package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class ProfileFrame extends BaseMobileFrame {
    public ProfileFrame() {
        super("PolicyCare Final Edition - 我的帳戶");
        title("我的帳戶");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JPanel user = card(30, 96, 330, 116);
        user.setLayout(null);
        JLabel icon = new JLabel(new UITheme.LineIcon("user", UITheme.BLUE, 52));
        icon.setBounds(26, 32, 56, 56); user.add(icon);
        JLabel name = UITheme.label("管理員", Font.BOLD, 16);
        name.setBounds(95, 30, 220, 26); user.add(name);
        JLabel email = UITheme.label("admin@policycare.com", Font.PLAIN, 14);
        email.setForeground(UITheme.MUTED);
        email.setBounds(95, 58, 220, 24); user.add(email);

        int y = 236;
        addMenu("個人資料", y, () -> new PersonalInfoFrame().setVisible(true)); y += 58;
        addMenu("變更密碼", y, () -> new ChangePasswordFrame().setVisible(true)); y += 58;
        addMenu("通知設定", y, () -> new NotificationSettingFrame().setVisible(true)); y += 58;
        addMenu("資料備份", y, () -> new BackupFrame().setVisible(true)); y += 58;
        addMenu("使用條款", y, () -> new TermsFrame().setVisible(true)); y += 58;
        addMenu("關於我們", y, () -> new AboutFrame().setVisible(true)); y += 70;

        JButton admin = new PCButton("後台管理入口", PCButton.Type.PRIMARY);
        admin.setBounds(30, y, 330, 50);
        content.add(admin);
        admin.addActionListener(e -> new AdminFrame().setVisible(true));

        JButton logout = new PCButton("登出登入", PCButton.Type.OUTLINE);
        logout.setBounds(30, y + 66, 330, 48);
        logout.setForeground(UITheme.RED);
        content.add(logout);
        logout.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });

        bottomNav("profile");
    }

    private void addMenu(String text, int y, Runnable action) {
        JButton btn = new PCButton(text + "  >", PCButton.Type.OUTLINE);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBounds(30, y, 330, 46);
        btn.addActionListener(e -> action.run());
        content.add(btn);
    }
}
