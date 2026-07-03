package component;

import util.UITheme;

import javax.swing.*;
import java.awt.*;

public class PCIcon extends JLabel {
    public PCIcon(String name) { this(name, UITheme.BLUE, 24); }
    public PCIcon(String name, Color color, int size) {
        super(new UITheme.LineIcon(name, color, size));
        setPreferredSize(new Dimension(size + 8, size + 8));
        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);
    }
}
