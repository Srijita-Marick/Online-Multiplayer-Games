package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateAccountScene extends Scene {

    private JPanel createAccountPanel;
    private JButton backButton;
    private JButton submitButton;

    public CreateAccountScene(Window window) {
        window.add(createAccountPanel);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginScene(window);
                createAccountPanel.setVisible(false);
            }
        });

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new GameLibraryScene(window);
                createAccountPanel.setVisible(false);
            }
        });
    }

}
