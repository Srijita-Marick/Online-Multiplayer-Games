package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class GameLibraryScene extends Scene {

    private JPanel panel;
    public GameLibraryScene(Window window) {
        panel = createPanel(0, 0, 1920, 1080, Color.YELLOW);

        window.add(panel);

        panel.add(createButton("Button 2", 100, 300, 300, 250, Color.black));


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.setVisible(false);
        new ProfileScene((Window) panel.getTopLevelAncestor());

    }
}
