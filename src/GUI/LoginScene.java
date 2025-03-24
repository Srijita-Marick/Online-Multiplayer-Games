package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginScene extends Scene {

    private JPanel panel;

    public LoginScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.GRAY);

        window.add(panel);

        panel.add(createButton("Create Account", 900, 600, 200, 150, CustomColor.CYAN));
        panel.add(createButton("Submit", 300, 600, 200, 150, CustomColor.CYAN));

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Create Account")) {
            new CreateAccountScene((Window) panel.getTopLevelAncestor());

        } else if (button.getText().equals("Submit")) {
            new GameLibraryScene((Window) panel.getTopLevelAncestor());

        }

        panel.setVisible(false);
    }
}
