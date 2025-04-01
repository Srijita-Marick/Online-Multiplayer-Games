package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileScene extends Scene {

    private JPanel profilePanel;
    private JButton backButton;

    public ProfileScene(Window window) {
        window.add(profilePanel);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profilePanel.setVisible(false);
                new GameLibraryScene(window);
            }
        });
    }

}
