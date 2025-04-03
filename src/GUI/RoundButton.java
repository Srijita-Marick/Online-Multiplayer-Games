package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoundButton extends JButton {
    public RoundButton(Dimension dimension) {
        super();
        setContentAreaFilled(false);
        setFocusPainted(false);
        setFocusable(false);
        setBorderPainted(false);
        setPreferredSize(dimension);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(CustomColor.WHITE_2);
        // Draw a round button
        g.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
        super.paintComponent(g);
    }
}
