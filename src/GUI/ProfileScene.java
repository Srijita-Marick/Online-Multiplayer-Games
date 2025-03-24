package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ProfileScene extends Scene {
    private JPanel panel;

    public ProfileScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.RED);

        window.add(panel);

        panel.add(createButton("Back", 900, 50, 100, 100, CustomColor.GREEN));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Back")) {
            new GameLibraryScene((Window) panel.getTopLevelAncestor());
        }

        panel.setVisible(false);
    }
}
