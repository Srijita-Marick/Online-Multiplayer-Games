package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

abstract class Scene implements ActionListener {

    public Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public Scene() {
    }

    public JPanel createPanel(double x, double y, double width, double height, Color color) {
        JPanel createdPanel = new JPanel();
        createdPanel.setBounds((int) x, (int) y, (int) width, (int) height);
        createdPanel.setBackground(color);
        createdPanel.setLayout(null);

        return createdPanel;
    }

    public JButton createButton(String text, double x, double y, double width, double height, Color color) {
        JButton button = new JButton();
        button.setBounds((int) x, (int) y, (int) width, (int) height);
        button.setBackground(color);
        button.setText(text);
        button.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
        button.setFocusable(false);
        button.addActionListener(this);

        return button;
    }
}
