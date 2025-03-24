package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ProfileScene extends Scene{
    private JPanel panel;

    public ProfileScene(Window window) {
        panel = createPanel(0, 0, 1920, 1080, Color.red);

        window.add(panel);

        panel.add(createButton("Button 3", 300, 100, 500, 150, Color.green));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.setVisible(false);
        new LeaderboardScene((Window) panel.getTopLevelAncestor());

    }
}
