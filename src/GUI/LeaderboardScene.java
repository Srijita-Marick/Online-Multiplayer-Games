package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LeaderboardScene extends Scene{
    private JPanel panel;

    public LeaderboardScene(Window window) {
        panel = createPanel(0, 0, 1920, 1080, Color.pink);

        window.add(panel);

        panel.add(createButton("Button 1", 100, 100, 200, 150, Color.white));


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.setVisible(false);
        new LoginScene((Window) panel.getTopLevelAncestor());

    }
}
