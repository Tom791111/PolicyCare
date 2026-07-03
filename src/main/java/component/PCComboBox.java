package component;

import util.UITheme;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class PCComboBox extends JComboBox<String> {
    public PCComboBox(String[] items) {
        super(items);
        setFont(UITheme.font(Font.PLAIN, 14));
        setForeground(UITheme.TEXT);
        setBackground(Color.WHITE);
        setFocusable(false);
        setBorder(new CompoundBorder(new LineBorder(UITheme.LINE, 1, true), new EmptyBorder(0, 10, 0, 10)));
        setPreferredSize(new Dimension(UITheme.INPUT_W, 46));
        setMaximumSize(new Dimension(UITheme.INPUT_W, 46));
    }
}
