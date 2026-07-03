package controller;

import component.*;
import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class BaseMobileFrame extends JFrame {
    protected JPanel content;

    public BaseMobileFrame(String title) {
        setTitle(title);
        setSize(UITheme.W, UITheme.H);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        content = new JPanel(null);
        content.setBackground(UITheme.BG);
        setContentPane(content);
    }

    protected JLabel title(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(UITheme.font(Font.BOLD, 20));
        label.setForeground(UITheme.TEXT);
        label.setBounds(60, 24, UITheme.W - 120, 36);
        content.add(label);
        return label;
    }

    protected JButton backButton() {
        JButton btn = new PCButton("←", PCButton.Type.ICON);
        btn.setBounds(18, 24, 38, 38);
        btn.addActionListener(e -> dispose());
        content.add(btn);
        return btn;
    }

    protected JButton bellButton() {
        JButton btn = new JButton(new UITheme.LineIcon("bell", UITheme.BLUE, 22));
        btn.setContentAreaFilled(false);
        btn.setBorder(null);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBounds(UITheme.W - 58, 24, 38, 38);
        content.add(btn);
        return btn;
    }

    protected JButton primaryButton(String text, int y) {
        JButton btn = new PCButton(text, PCButton.Type.PRIMARY);
        btn.setBounds(24, y, UITheme.W - 48, 50);
        content.add(btn);
        return btn;
    }

    protected JButton outlineButton(String text, int y) {
        JButton btn = new PCButton(text, PCButton.Type.OUTLINE);
        btn.setBounds(24, y, UITheme.W - 48, 48);
        content.add(btn);
        return btn;
    }

    protected JPanel card(int x, int y, int w, int h) {
        JPanel p = new PCCard();
        p.setBounds(x, y, w, h);
        content.add(p);
        return p;
    }

    protected JLabel label(String text, int x, int y, int w, int h) {
        JLabel l = UITheme.label(text, Font.PLAIN, 14);
        l.setBounds(x, y, w, h);
        content.add(l);
        return l;
    }

    protected JTextField textField(String placeholder, int x, int y, int w, int h) {
        JTextField field = new PCTextField(placeholder);
        field.setBounds(x, y, w, h);
        content.add(field);
        return field;
    }

    protected JComboBox<String> comboBox(String[] items, int x, int y, int w, int h) {
        JComboBox<String> combo = new PCComboBox(items);
        combo.setBounds(x, y, w, h);
        content.add(combo);
        return combo;
    }

    protected void bottomNav(String active) {
        PCBottomNavigation nav = new PCBottomNavigation(active);
        nav.setBounds(0, UITheme.H - UITheme.NAV_H - 28, UITheme.W, UITheme.NAV_H);
        content.add(nav);
    }
}
