package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PCTopBar extends JPanel {
    public PCTopBar(String title, boolean showBack, boolean showBell) {
        setLayout(null);
        setOpaque(false);
        setPreferredSize(new Dimension(UITheme.W, UITheme.HEADER_H));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(UITheme.font(Font.BOLD, 20));
        titleLabel.setForeground(UITheme.TEXT);
        titleLabel.setBounds(60, 22, UITheme.W - 120, 36);
        add(titleLabel);

        if (showBack) {
            PCButton back = new PCButton("←", PCButton.Type.ICON);
            back.setBounds(18, 24, 38, 38);
            back.addActionListener(e -> SwingUtilities.getWindowAncestor(this).dispose());
            add(back);
        }
        if (showBell) {
            JButton bell = new JButton(new UITheme.LineIcon("bell", UITheme.BLUE, 22));
            bell.setContentAreaFilled(false);
            bell.setBorder(null);
            bell.setFocusPainted(false);
            bell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            bell.setBounds(UITheme.W - 58, 24, 38, 38);
            add(bell);
        }
    }
}
