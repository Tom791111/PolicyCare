package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends BaseMobileFrame {
    public AdminFrame() {
        super("PolicyCare Final Edition - 後台管理");
        backButton();
        title("後台管理");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JLabel sub = UITheme.label("管理保單資料、使用者、理賠與系統紀錄", Font.PLAIN, 13);
        sub.setForeground(UITheme.MUTED);
        sub.setBounds(24, 75, 342, 24);
        content.add(sub);

        addMenu("使用者管理", "user", 122, () -> new UserManageFrame().setVisible(true));
        addMenu("保單管理", "policy", 188, () -> new PolicyManageFrame().setVisible(true));
        addMenu("保險公司管理", "shield", 254, () -> new CompanyManageFrame().setVisible(true));
        addMenu("險種管理", "chart", 320, () -> new CategoryManageFrame().setVisible(true));
        addMenu("理賠管理", "bell", 386, () -> new ClaimManageFrame().setVisible(true));
        addMenu("系統紀錄", "search", 452, () -> new SystemLogFrame().setVisible(true));

        JPanel stat = card(24, 540, 342, 120);
        stat.setLayout(null);
        JLabel t = UITheme.label("後台總覽", Font.BOLD, 16);
        t.setBounds(18, 16, 160, 24); stat.add(t);
        JLabel a = UITheme.label("使用者 3 位   保單 3 張", Font.PLAIN, 13);
        a.setBounds(18, 48, 260, 22); stat.add(a);
        JLabel b = UITheme.label("理賠 1 筆     系統紀錄 6 筆", Font.PLAIN, 13);
        b.setBounds(18, 76, 260, 22); stat.add(b);

        JButton dash = new PCButton("進入後台儀表板", PCButton.Type.PRIMARY);
        dash.setBounds(24, 690, 342, 48);
        content.add(dash);
        dash.addActionListener(e -> new AdminDashboardFrame().setVisible(true));
    }

    private void addMenu(String text, String icon, int y, Runnable action) {
        JButton btn = new PCButton("   " + text + "  >", PCButton.Type.OUTLINE);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBounds(34, y, 322, 54);
        btn.addActionListener(e -> action.run());
        content.add(btn);

        JLabel ic = new JLabel(new UITheme.LineIcon(icon, UITheme.BLUE, 22));
        ic.setBounds(46, y + 16, 24, 24);
        content.add(ic);
    }
}
