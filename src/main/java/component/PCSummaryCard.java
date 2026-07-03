package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PCSummaryCard extends PCCard {
    public PCSummaryCard(String title, String value, String iconName) {
        super(Color.WHITE, 22);
        setLayout(null);
        PCIcon icon = new PCIcon(iconName, UITheme.BLUE, 24);
        icon.setBounds(14, 12, 34, 34);
        add(icon);
        JLabel t = new JLabel(title);
        t.setFont(UITheme.font(Font.PLAIN, 12));
        t.setForeground(UITheme.MUTED);
        t.setBounds(56, 10, 110, 22);
        add(t);
        JLabel v = new JLabel(value);
        v.setFont(UITheme.font(Font.BOLD, 18));
        v.setForeground(UITheme.TEXT);
        v.setBounds(56, 32, 120, 28);
        add(v);
    }
}
