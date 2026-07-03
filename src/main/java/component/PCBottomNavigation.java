package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PCBottomNavigation extends JPanel {
    public PCBottomNavigation(String active) {
        setLayout(new GridLayout(1, 5));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.LINE));
        addItem("home", "首頁", active);
        addItem("policy", "保單", active);
        addItem("chart", "分析", active);
        addItem("camera", "拍照", active);
        addItem("user", "我的", active);
    }

    private void addItem(String icon, String text, String active) {
        boolean selected = text.equals(active) || icon.equalsIgnoreCase(active);
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
        item.setBorder(BorderFactory.createEmptyBorder(8, 0, 6, 0));
        JLabel i = new JLabel(new UITheme.LineIcon(icon, selected ? UITheme.BLUE : UITheme.MUTED, 22));
        i.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel t = new JLabel(text);
        t.setFont(UITheme.font(Font.BOLD, 11));
        t.setForeground(selected ? UITheme.BLUE : UITheme.MUTED);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        item.add(i);
        item.add(Box.createVerticalStrut(3));
        item.add(t);
        add(item);
    }
}
