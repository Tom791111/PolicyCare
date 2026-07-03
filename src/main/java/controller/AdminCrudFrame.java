package controller;

import component.PCButton;
import util.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AdminCrudFrame extends BaseMobileFrame {
    protected final DefaultListModel<String> model = new DefaultListModel<>();
    protected final JList<String> list = new JList<>(model);
    protected final JTextField search = new JTextField();
    protected final String moduleName;
    protected final String[] fields;

    public AdminCrudFrame(String moduleName, String iconType, String[] fields, String[] sampleData) {
        super("PolicyCare - " + moduleName);
        this.moduleName = moduleName;
        this.fields = fields;

        backButton();
        title(moduleName);
        bellButton().addActionListener(e -> new NotificationFrame().setVisible(true));

        JLabel icon = new JLabel(new UITheme.LineIcon(iconType, UITheme.BLUE, 34));
        icon.setBounds(28, 86, 42, 42);
        content.add(icon);

        JLabel sub = UITheme.label("後台管理 / " + moduleName, Font.BOLD, 16);
        sub.setBounds(76, 86, 220, 24);
        content.add(sub);

        JLabel hint = UITheme.label("可新增、查詢、修改、刪除資料", Font.PLAIN, 12);
        hint.setForeground(UITheme.MUTED);
        hint.setBounds(76, 112, 260, 20);
        content.add(hint);

        search.setFont(UITheme.font(Font.PLAIN, 14));
        search.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.LINE),
                new EmptyBorder(0, 12, 0, 12)
        ));
        search.setBounds(24, 150, 250, 42);
        content.add(search);

        JButton searchBtn = new PCButton("搜尋", PCButton.Type.PRIMARY);
        searchBtn.setBounds(282, 150, 84, 42);
        content.add(searchBtn);
        searchBtn.addActionListener(e -> filter());

        JPanel toolbar = new JPanel(new GridLayout(1, 4, 8, 0));
        toolbar.setOpaque(false);
        toolbar.setBounds(24, 205, 342, 42);
        content.add(toolbar);

        JButton add = new PCButton("新增", PCButton.Type.OUTLINE);
        JButton edit = new PCButton("修改", PCButton.Type.OUTLINE);
        JButton del = new PCButton("刪除", PCButton.Type.OUTLINE);
        JButton reload = new PCButton("重整", PCButton.Type.OUTLINE);
        toolbar.add(add); toolbar.add(edit); toolbar.add(del); toolbar.add(reload);

        list.setFont(UITheme.font(Font.PLAIN, 14));
        list.setFixedCellHeight(64);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.setBorder(new EmptyBorder(8, 8, 8, 8));
        JScrollPane sp = new JScrollPane(list);
        sp.setBorder(BorderFactory.createLineBorder(UITheme.LINE));
        sp.setBounds(24, 265, 342, 410);
        content.add(sp);

        JLabel footer = UITheme.label("點選清單資料後可修改或刪除", Font.PLAIN, 12);
        footer.setForeground(UITheme.MUTED);
        footer.setBounds(24, 690, 342, 24);
        content.add(footer);

        JButton export = new PCButton("匯出報表 / 備份", PCButton.Type.PRIMARY);
        export.setBounds(24, 720, 342, 48);
        content.add(export);

        for (String s : sampleData) model.addElement(s);

        add.addActionListener(e -> addItem());
        edit.addActionListener(e -> editItem());
        del.addActionListener(e -> deleteItem());
        reload.addActionListener(e -> reload(sampleData));
        export.addActionListener(e -> JOptionPane.showMessageDialog(this, moduleName + " 已產生模擬報表。\n後續可串接 Excel / PDF 匯出。"));
    }

    protected void reload(String[] sampleData) {
        search.setText("");
        model.clear();
        for (String s : sampleData) model.addElement(s);
    }

    protected void filter() {
        String key = search.getText().trim();
        if (key.isEmpty()) {
            JOptionPane.showMessageDialog(this, "請輸入搜尋關鍵字");
            return;
        }
        for (int i = 0; i < model.size(); i++) {
            if (model.get(i).contains(key)) {
                list.setSelectedIndex(i);
                list.ensureIndexIsVisible(i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "查無資料：" + key);
    }

    protected void addItem() {
        String result = formDialog("新增" + moduleName, null);
        if (result != null && !result.trim().isEmpty()) {
            model.addElement(result);
            JOptionPane.showMessageDialog(this, "新增成功");
        }
    }

    protected void editItem() {
        int index = list.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "請先選擇要修改的資料");
            return;
        }
        String result = formDialog("修改" + moduleName, model.get(index));
        if (result != null && !result.trim().isEmpty()) {
            model.set(index, result);
            JOptionPane.showMessageDialog(this, "修改成功");
        }
    }

    protected void deleteItem() {
        int index = list.getSelectedIndex();
        if (index < 0) {
            JOptionPane.showMessageDialog(this, "請先選擇要刪除的資料");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "確定刪除此筆資料？", "確認刪除", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            model.remove(index);
            JOptionPane.showMessageDialog(this, "刪除成功");
        }
    }

    protected String formDialog(String title, String oldValue) {
        JPanel panel = new JPanel(new GridLayout(fields.length, 2, 8, 8));
        JTextField[] inputs = new JTextField[fields.length];
        for (int i = 0; i < fields.length; i++) {
            panel.add(new JLabel(fields[i]));
            inputs[i] = new JTextField();
            panel.add(inputs[i]);
        }
        if (oldValue != null) inputs[0].setText(oldValue);
        int ok = JOptionPane.showConfirmDialog(this, panel, title, JOptionPane.OK_CANCEL_OPTION);
        if (ok != JOptionPane.OK_OPTION) return null;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            String v = inputs[i].getText().trim();
            if (v.isEmpty()) v = "未填寫";
            if (i > 0) sb.append("｜");
            sb.append(fields[i]).append("：").append(v);
        }
        return sb.toString();
    }

    protected String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
