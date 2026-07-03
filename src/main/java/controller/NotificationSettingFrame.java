package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class NotificationSettingFrame extends BaseMobileFrame {
    public NotificationSettingFrame() {
        super("PolicyCare Final Edition - 通知設定");
        backButton();
        title("通知設定");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JPanel c = card(30, 110, 330, 250);
        c.setLayout(null);
        JLabel t = UITheme.label("提醒項目", Font.BOLD, 16);
        t.setBounds(18, 18, 200, 24); c.add(t);
        JCheckBox expire = cb("保單到期提醒", 58, true); c.add(expire);
        JCheckBox pay = cb("保費繳費提醒", 98, true); c.add(pay);
        JCheckBox claim = cb("理賠進度通知", 138, true); c.add(claim);
        JComboBox<String> days = new JComboBox<>(new String[]{"7 天前提醒", "14 天前提醒", "30 天前提醒", "60 天前提醒"});
        days.setBounds(18, 185, 294, 42);
        days.setFont(UITheme.font(Font.PLAIN, 14));
        c.add(days);

        JButton save = new PCButton("儲存通知設定", PCButton.Type.PRIMARY);
        save.setBounds(30, 390, 330, 50);
        content.add(save);
        save.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "通知設定已儲存\n" + days.getSelectedItem() + "\n到期：" + (expire.isSelected()?"開":"關") + "｜繳費：" + (pay.isSelected()?"開":"關") + "｜理賠：" + (claim.isSelected()?"開":"關")));

        bottomNav("profile");
    }

    private JCheckBox cb(String text, int y, boolean selected) {
        JCheckBox b = new JCheckBox(text, selected);
        b.setFont(UITheme.font(Font.PLAIN, 14));
        b.setOpaque(false);
        b.setBounds(18, y, 260, 30);
        return b;
    }
}
