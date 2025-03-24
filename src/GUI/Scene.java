package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

abstract class Scene implements ActionListener {

    public Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public Scene() {
    }

    public JPanel createPanel(int x, int y, int width, int height, Color color) {
        JPanel createdPanel = new JPanel();
        createdPanel.setBounds(x, y, width, height);
        createdPanel.setBackground(color);
        createdPanel.setLayout(null);

        return createdPanel;
    }

    public JButton createButton(String text, int x, int y, int width, int height, Color color) {
        JButton button = new JButton();
        button.setBounds(x, y, width, height);
        button.setBackground(color);
        button.setText(text);
        button.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        button.setFocusable(false);
        button.addActionListener(this);

        return button;
    }

    // If you want to set a custom font
    public JButton createButton(String text, Font font, int x, int y, int width, int height, Color color) {
        JButton button = new JButton();
        button.setBounds(x, y, width, height);
        button.setBackground(color);
        button.setText(text);
        button.setFont(font);
        button.setFocusable(false);
        button.addActionListener(this);

        return button;
    }
}
