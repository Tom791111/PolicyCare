package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PCNotificationCard extends PCCard {
    public PCNotificationCard(String title, String message, String level) {
        super(Color.WHITE, 20);
        setLayout(null);
        Color color = "danger".equals(level) ? UITheme.RED : "warning".equals(level) ? UITheme.ORANGE : UITheme.BLUE;
        add(new PCIcon("bell", color, 24)).setBounds(14, 16, 36, 36);
        JLabel t = new JLabel(title);
        t.setFont(UITheme.font(Font.BOLD, 15));
        t.setForeground(UITheme.TEXT);
        t.setBounds(60, 12, 245, 24);
        add(t);
        JLabel m = new JLabel(message);
        m.setFont(UITheme.font(Font.PLAIN, 12));
        m.setForeground(UITheme.MUTED);
        m.setBounds(60, 38, 245, 22);
        add(m);
    }
}
