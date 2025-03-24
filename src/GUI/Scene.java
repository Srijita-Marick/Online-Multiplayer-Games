package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

abstract class Scene implements ActionListener {

    private JPanel panel;

    public Scene() {

    }

    public JPanel createPanel(int x, int y, int width, int height, Color color) {
        panel = new JPanel();

        panel.setBounds(x, y, width, height);
        panel.setBackground(color);
        panel.setLayout(null);

        return panel;
    }

    public JButton createButton(String text, int x, int y, int width, int height, Color color) {
        JButton button = new JButton();
        button.setBounds(x, y, width, height);
        button.setBackground(color);
        button.setText(text);
        button.setFont(new Font("Comic Sans MS", Font.PLAIN, 25));
        button.setFocusable(false);
        button.addActionListener(this);

        return button;
    }
}
