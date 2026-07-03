package util;

import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;
import javax.swing.border.*;

public class UITheme {
    public static final int W = 390;
    public static final int H = 844;
    public static final int HEADER_H = 72;
    public static final int NAV_H = 72;
    public static final int SIDE = 18;
    // Swing 視窗包含捲軸與邊框，內容寬度稍微縮小，避免右側被切掉。
    public static final int CONTENT_W = 320;
    public static final int INPUT_W = CONTENT_W;

    public static final Color BLUE = new Color(31, 86, 214);
    public static final Color BLUE_DARK = new Color(18, 55, 145);
    public static final Color BLUE_LIGHT = new Color(232, 240, 255);
    public static final Color BG = new Color(247, 249, 252);
    public static final Color CARD = Color.WHITE;
    public static final Color TEXT = new Color(25, 32, 44);
    public static final Color MUTED = new Color(120, 130, 150);
    public static final Color LINE = new Color(226, 232, 240);
    public static final Color GREEN = new Color(52, 168, 83);
    public static final Color RED = new Color(230, 72, 72);
    public static final Color ORANGE = new Color(245, 158, 11);
    public static final Color PURPLE = new Color(124, 58, 237);

    public static Font font(int style, int size) {
        return new Font("Microsoft JhengHei", style, size);
    }

    public static JLabel label(String text, int style, int size) {
        JLabel l = new JLabel(text);
        l.setFont(font(style, size));
        l.setForeground(TEXT);
        return l;
    }

    public static JPanel page() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(BG);
        return p;
    }

    public static JPanel content() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(18, SIDE, 18, SIDE));
        p.setAlignmentX(Component.CENTER_ALIGNMENT);
        return p;
    }

    public static JScrollPane scroll(JPanel inner) {
        JScrollPane sp = new JScrollPane(inner);
        sp.setBorder(null);
        sp.getViewport().setBackground(BG);
        sp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        sp.getVerticalScrollBar().setUnitIncrement(18);
        return sp;
    }

    public static JPanel card() {
        RoundedPanel p = new RoundedPanel(22, CARD);
        p.setLayout(new BorderLayout());
        p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.setAlignmentX(Component.CENTER_ALIGNMENT);
        return p;
    }

    public static JPanel softCard() {
        RoundedPanel p = new RoundedPanel(22, BLUE_LIGHT);
        p.setLayout(new BorderLayout());
        p.setBorder(new EmptyBorder(16, 16, 16, 16));
        p.setAlignmentX(Component.CENTER_ALIGNMENT);
        return p;
    }

    public static JTextField input(String placeholder) {
        JTextField f = new JTextField();
        f.setFont(font(Font.PLAIN, 14));
        f.setForeground(TEXT);
        f.setBackground(Color.WHITE);
        f.setToolTipText(placeholder);
        f.setBorder(new CompoundBorder(new LineBorder(LINE, 1, true), new EmptyBorder(0, 14, 0, 14)));
        f.setPreferredSize(new Dimension(INPUT_W, 46));
        f.setMaximumSize(new Dimension(INPUT_W, 46));
        return f;
    }

    public static JButton btn(String text) {
        JButton b = new JButton(text);
        b.setFont(font(Font.BOLD, 15));
        b.setForeground(Color.WHITE);
        b.setBackground(BLUE);
        b.setFocusPainted(false);
        b.setBorder(new EmptyBorder(12, 18, 12, 18));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton outline(String text) {
        JButton b = new JButton(text);
        b.setFont(font(Font.BOLD, 14));
        b.setForeground(BLUE);
        b.setBackground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(new CompoundBorder(new LineBorder(BLUE, 1, true), new EmptyBorder(10, 16, 10, 16)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton ghost(String text) {
        JButton b = new JButton(text);
        b.setFont(font(Font.BOLD, 13));
        b.setForeground(MUTED);
        b.setBorder(null);
        b.setContentAreaFilled(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JLabel icon(String name, Color color, int size) {
        JLabel l = new JLabel(new LineIcon(name, color, size));
        l.setPreferredSize(new Dimension(size + 6, size + 6));
        return l;
    }



    // ===== PolicyCare Design System compatibility methods =====
    // 保留舊版 Frame 可用的方法名稱，避免 BaseMobileFrame / 其他頁面紅字。
    public static JButton primaryButton(String text) {
        return new component.PCButton(text, component.PCButton.Type.PRIMARY);
    }

    public static JButton iconButton(String text) {
        return new component.PCButton(text, component.PCButton.Type.ICON);
    }

    public static JTextField textField(String placeholder) {
        return new component.PCTextField(placeholder);
    }

    public static JComboBox<String> comboBox(String[] items) {
        return new component.PCComboBox(items);
    }

    public static JLabel label(String text, int size, int style, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(font(style, size));
        l.setForeground(color);
        return l;
    }

    public static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color color;
        public RoundedPanel(int radius, Color color) {
            this.radius = radius;
            this.color = color;
            setOpaque(false);
        }
        @Override protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            g2.setColor(new Color(226, 232, 240));
            g2.draw(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, radius, radius));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static class LineIcon implements Icon {
        private final String type;
        private final Color color;
        private final int size;
        public LineIcon(String type, Color color, int size) {
            this.type = type;
            this.color = color;
            this.size = size;
        }
        public int getIconWidth() { return size; }
        public int getIconHeight() { return size; }
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(Math.max(2f, size / 12f), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int s = size;
            int cx = x + s / 2;
            int cy = y + s / 2;
            switch (type) {
                case "home":
                    g2.drawLine(x+s/6, y+s/2, cx, y+s/5); g2.drawLine(cx, y+s/5, x+s*5/6, y+s/2);
                    g2.drawRoundRect(x+s/4, y+s/2, s/2, s/3, 4, 4); break;
                case "policy":
                    g2.drawRoundRect(x+s/4, y+s/8, s/2, s*3/4, 5, 5); g2.drawLine(x+s/3, y+s/3, x+s*2/3, y+s/3); g2.drawLine(x+s/3, y+s/2, x+s*2/3, y+s/2); break;
                case "chart":
                    g2.drawLine(x+s/5, y+s*4/5, x+s*4/5, y+s*4/5); g2.drawLine(x+s/4, y+s*4/5, x+s/4, y+s/2); g2.drawLine(cx, y+s*4/5, cx, y+s/4); g2.drawLine(x+s*3/4, y+s*4/5, x+s*3/4, y+s/3); break;
                case "camera":
                    g2.drawRoundRect(x+s/6, y+s/3, s*2/3, s/2, 8, 8); g2.drawOval(x+s/3, y+s*5/12, s/3, s/3); g2.drawLine(x+s/3, y+s/3, x+s*2/5, y+s/5); g2.drawLine(x+s*2/5, y+s/5, x+s*3/5, y+s/5); g2.drawLine(x+s*3/5, y+s/5, x+s*2/3, y+s/3); break;
                case "user":
                    g2.drawOval(x+s/3, y+s/6, s/3, s/3); g2.drawArc(x+s/5, y+s/2, s*3/5, s/2, 0, 180); break;
                case "bell":
                    g2.drawArc(x+s/4, y+s/5, s/2, s/2, 0, 180); g2.drawLine(x+s/4, y+s/2, x+s/5, y+s*3/4); g2.drawLine(x+s*3/4, y+s/2, x+s*4/5, y+s*3/4); g2.drawLine(x+s/5, y+s*3/4, x+s*4/5, y+s*3/4); g2.drawLine(cx, y+s*3/4, cx, y+s*5/6); break;
                case "plus":
                    g2.drawLine(cx, y+s/4, cx, y+s*3/4); g2.drawLine(x+s/4, cy, x+s*3/4, cy); break;
                case "shield":
                    Polygon poly = new Polygon(new int[]{cx,x+s*4/5,x+s*3/4,cx,x+s/4,x+s/5}, new int[]{y+s/8,y+s/4,y+s*3/5,y+s*7/8,y+s*3/5,y+s/4}, 6); g2.drawPolygon(poly); g2.drawLine(x+s/3, cy, x+s*9/20, y+s*2/3); g2.drawLine(x+s*9/20, y+s*2/3, x+s*2/3, y+s/3); break;
                case "search":
                    g2.drawOval(x+s/5, y+s/5, s/2, s/2); g2.drawLine(x+s*3/5, y+s*3/5, x+s*4/5, y+s*4/5); break;
                default:
                    g2.drawOval(x+s/4, y+s/4, s/2, s/2);
            }
            g2.dispose();
        }
    }
}
