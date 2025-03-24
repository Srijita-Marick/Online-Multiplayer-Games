package GUI;

import GUI.Scene;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LoginScene extends Scene {

    private JPanel panel;

    public LoginScene(Window window) {
        panel = createPanel(0, 0, 1920, 1080, Color.GRAY);

        window.add(panel);

        panel.add(createButton("Button 1", 100, 100, 200, 150, Color.cyan));


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.setVisible(false);
        new GameLibraryScene((Window) panel.getTopLevelAncestor());

    }
}
