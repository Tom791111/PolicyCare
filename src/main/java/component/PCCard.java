package component;

import util.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class PCCard extends JPanel {
    private final int radius;
    private Color backgroundColor;
    private Color borderColor = UITheme.LINE;

    public PCCard() { this(UITheme.CARD, 22); }
    public PCCard(Color backgroundColor) { this(backgroundColor, 22); }
    public PCCard(Color backgroundColor, int radius) {
        this.backgroundColor = backgroundColor;
        this.radius = radius;
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(16, 16, 16, 16));
        setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public void setBorderColor(Color borderColor) { this.borderColor = borderColor; repaint(); }
    public void setCardColor(Color backgroundColor) { this.backgroundColor = backgroundColor; repaint(); }

    @Override protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(backgroundColor);
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
        g2.setColor(borderColor);
        g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
        g2.dispose();
        super.paintComponent(g);
    }
}
