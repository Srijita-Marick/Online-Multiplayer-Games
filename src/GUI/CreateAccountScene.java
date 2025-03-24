package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class CreateAccountScene extends Scene {
    private JPanel panel;

    public CreateAccountScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.ORANGE);

        window.add(panel);

        panel.add(createButton("Back", 50, 50, 100, 100, CustomColor.CYAN));
        panel.add(createButton("Submit", 600, 600, 200, 150, CustomColor.CYAN));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Back")) {
            new LoginScene((Window) panel.getTopLevelAncestor());

        } else if (button.getText().equals("Submit")) {
            new GameLibraryScene((Window) panel.getTopLevelAncestor());

        }

        panel.setVisible(false);

    }
}
