package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PCPolicyCard extends PCCard {
    public PCPolicyCard(String company, String type, String amount, String expireDate) {
        super(Color.WHITE, 22);
        setLayout(null);
        add(new PCIcon("shield", UITheme.BLUE, 28)).setBounds(14, 16, 42, 42);
        JLabel c = new JLabel(company);
        c.setFont(UITheme.font(Font.BOLD, 16));
        c.setForeground(UITheme.TEXT);
        c.setBounds(66, 12, 180, 24);
        add(c);
        JLabel ty = new JLabel(type + "｜有效");
        ty.setFont(UITheme.font(Font.PLAIN, 12));
        ty.setForeground(UITheme.MUTED);
        ty.setBounds(66, 38, 180, 22);
        add(ty);
        JLabel a = new JLabel(amount);
        a.setHorizontalAlignment(SwingConstants.RIGHT);
        a.setFont(UITheme.font(Font.BOLD, 16));
        a.setForeground(UITheme.BLUE);
        a.setBounds(210, 16, 90, 24);
        add(a);
        JLabel e = new JLabel("到期 " + expireDate, SwingConstants.RIGHT);
        e.setFont(UITheme.font(Font.PLAIN, 11));
        e.setForeground(UITheme.MUTED);
        e.setBounds(190, 42, 110, 22);
        add(e);
    }
}
