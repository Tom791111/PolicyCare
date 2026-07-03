package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SystemLogFrame extends BaseMobileFrame {
    public SystemLogFrame() {
        super("PolicyCare - 系統紀錄");
        backButton();
        title("系統紀錄");
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JLabel sub = UITheme.label("登入、資料異動、後台操作紀錄", Font.PLAIN, 13);
        sub.setForeground(UITheme.MUTED);
        sub.setBounds(24, 82, 342, 24);
        content.add(sub);

        DefaultListModel<String> model = new DefaultListModel<>();
        model.addElement("2026-07-03 10:55｜管理員登入後台");
        model.addElement("2026-07-03 10:56｜新增保單 DEMO1002");
        model.addElement("2026-07-03 10:57｜修改使用者 王小明");
        model.addElement("2026-07-03 10:58｜查看理賠申請 #CLM001");
        model.addElement("2026-07-03 10:59｜匯出保單報表");
        model.addElement("2026-07-03 11:00｜系統備份完成");

        JList<String> list = new JList<>(model);
        list.setFont(UITheme.font(Font.PLAIN, 13));
        list.setFixedCellHeight(54);
        list.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane sp = new JScrollPane(list);
        sp.setBorder(BorderFactory.createLineBorder(UITheme.LINE));
        sp.setBounds(24, 125, 342, 530);
        content.add(sp);

        JButton clear = new PCButton("清除畫面紀錄", PCButton.Type.OUTLINE);
        clear.setBounds(24, 680, 160, 48);
        content.add(clear);
        clear.addActionListener(e -> model.clear());

        JButton export = new PCButton("匯出紀錄", PCButton.Type.PRIMARY);
        export.setBounds(196, 680, 170, 48);
        content.add(export);
        export.addActionListener(e -> JOptionPane.showMessageDialog(this, "系統紀錄已匯出。\n後續可串接 CSV / Excel / PDF。"));
    }
}
