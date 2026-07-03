package component;

import util.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class PCButton extends JButton {
    public enum Type { PRIMARY, OUTLINE, GHOST, ICON }
    private final Type type;
    private final int radius;

    public PCButton(String text) { this(text, Type.PRIMARY); }
    public PCButton(String text, Type type) {
        super(text);
        this.type = type;
        this.radius = type == Type.ICON ? 18 : 20;
        setFont(UITheme.font(Font.BOLD, type == Type.ICON ? 16 : 15));
        setFocusPainted(false);
        setBorder(new EmptyBorder(10, 16, 10, 16));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setContentAreaFilled(false);
        setOpaque(false);
        if (type == Type.PRIMARY) setForeground(Color.WHITE);
        if (type == Type.OUTLINE || type == Type.GHOST || type == Type.ICON) setForeground(UITheme.BLUE);
    }

    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth() - 1;
        int h = getHeight() - 1;
        if (type == Type.PRIMARY) {
            g2.setColor(UITheme.BLUE);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, radius, radius));
        } else if (type == Type.OUTLINE) {
            g2.setColor(Color.WHITE);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, radius, radius));
            g2.setColor(UITheme.BLUE);
            g2.draw(new RoundRectangle2D.Double(0, 0, w, h, radius, radius));
        } else if (type == Type.ICON) {
            g2.setColor(UITheme.BLUE_LIGHT);
            g2.fill(new RoundRectangle2D.Double(0, 0, w, h, radius, radius));
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
