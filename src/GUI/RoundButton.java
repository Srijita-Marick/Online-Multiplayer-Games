package GUI;

import javax.swing.*;
import java.awt.*;

public class RoundButton extends JButton {
    public RoundButton() {
        super();
        setContentAreaFilled(false);
        setFocusPainted(false);
        setFocusable(false);
        setBorderPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(CustomColor.BLUE_1);
        // Draw a round button
        g.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
        super.paintComponent(g);
    }
}
