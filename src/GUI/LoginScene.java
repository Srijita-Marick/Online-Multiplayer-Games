package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginScene extends Scene {

    private JPanel loginPanel;
    private JButton createAccountButton;
    private JButton submitButton;

    public LoginScene(Window window) {
        window.add(loginPanel);

        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPanel.setVisible(false);
                new CreateAccountScene(window);
            }
        });

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPanel.setVisible(false);
                new GameLibraryScene(window);
            }
        });
    }

}
