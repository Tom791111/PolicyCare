package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends BaseMobileFrame {
    public AdminDashboardFrame() {
        super("PolicyCare - 後台儀表板");
        backButton();
        title("後台儀表板");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JPanel blue = card(24, 92, 342, 120);
        blue.setLayout(null);
        blue.setBackground(UITheme.BLUE);
        JLabel t = UITheme.label("後台營運總覽", Font.BOLD, 15);
        t.setForeground(Color.WHITE); t.setBounds(18, 18, 180, 24); blue.add(t);
        JLabel n = UITheme.label("20 張資料表 / 6 個管理模組", Font.BOLD, 22);
        n.setForeground(Color.WHITE); n.setBounds(18, 50, 300, 36); blue.add(n);

        addStat("使用者", "3 位", 235, () -> new UserManageFrame().setVisible(true));
        addStat("保單", "3 張", 310, () -> new PolicyManageFrame().setVisible(true));
        addStat("公司", "3 家", 385, () -> new CompanyManageFrame().setVisible(true));
        addStat("理賠", "2 筆", 460, () -> new ClaimManageFrame().setVisible(true));

        JButton log = new PCButton("查看系統紀錄", PCButton.Type.PRIMARY);
        log.setBounds(24, 570, 342, 48); content.add(log);
        log.addActionListener(e -> new SystemLogFrame().setVisible(true));

        JButton backAdmin = new PCButton("返回後台管理", PCButton.Type.OUTLINE);
        backAdmin.setBounds(24, 635, 342, 48); content.add(backAdmin);
        backAdmin.addActionListener(e -> dispose());
    }

    private void addStat(String name, String value, int y, Runnable action) {
        JButton b = new PCButton(name + "     " + value + "     >", PCButton.Type.OUTLINE);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBounds(24, y, 342, 54);
        b.addActionListener(e -> action.run());
        content.add(b);
    }
}
