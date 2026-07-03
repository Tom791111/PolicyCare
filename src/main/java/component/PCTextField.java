package component;

import util.UITheme;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class PCTextField extends JTextField {
    public PCTextField(String placeholder) {
        setFont(UITheme.font(Font.PLAIN, 14));
        setForeground(UITheme.TEXT);
        setBackground(Color.WHITE);
        setToolTipText(placeholder);
        setBorder(new CompoundBorder(new LineBorder(UITheme.LINE, 1, true), new EmptyBorder(0, 14, 0, 14)));
        setPreferredSize(new Dimension(UITheme.INPUT_W, 46));
        setMaximumSize(new Dimension(UITheme.INPUT_W, 46));
    }
}
