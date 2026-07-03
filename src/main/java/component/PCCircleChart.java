package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class PCCircleChart extends JPanel {
    private final LinkedHashMap<String, Integer> data = new LinkedHashMap<>();
    private final Color[] colors = {UITheme.BLUE, UITheme.GREEN, UITheme.ORANGE, UITheme.PURPLE, UITheme.RED};

    public PCCircleChart() {
        setOpaque(false);
        data.put("壽險", 40);
        data.put("醫療", 25);
        data.put("意外", 20);
        data.put("產險", 15);
    }

    public void setData(Map<String, Integer> values) {
        data.clear();
        data.putAll(values);
        repaint();
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int size = Math.min(getWidth(), getHeight()) - 18;
        int x = (getWidth() - size) / 2;
        int y = 8;
        int total = data.values().stream().mapToInt(Integer::intValue).sum();
        int start = 90;
        int idx = 0;
        for (Integer value : data.values()) {
            int arc = Math.round(360f * value / Math.max(total, 1));
            g2.setColor(colors[idx % colors.length]);
            g2.fillArc(x, y, size, size, start, -arc);
            start -= arc;
            idx++;
        }
        g2.setColor(UITheme.CARD);
        int inner = (int) (size * 0.55);
        g2.fillOval(x + (size - inner) / 2, y + (size - inner) / 2, inner, inner);
        g2.setColor(UITheme.TEXT);
        g2.setFont(UITheme.font(Font.BOLD, 16));
        String text = "總保障";
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(text, getWidth()/2 - fm.stringWidth(text)/2, y + size/2 + 5);
        g2.dispose();
    }
}
