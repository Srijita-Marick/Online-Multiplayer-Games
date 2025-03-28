package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginScene extends Scene{

    private JPanel loginPanel;
    private JButton createAccountButton;
    private JButton submitButton;
    private JPasswordField passwordField;
    private JTextField usernameField;
    private JPanel loginInfoPanel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    public LoginScene(Window window) {
        window.add(loginPanel);
        window.add(loginInfoPanel);

        loginInfoPanel.setLayout(new BoxLayout(loginInfoPanel, BoxLayout.Y_AXIS));
        loginPanel.setBackground(CustomColor.BLUE_2);

        usernameField.setSize(100,100);
        passwordField.setSize(100,100);
    }

    private void initializeComponents(Window window) {
        loginPanel = new JPanel();
        loginInfoPanel = new JPanel();
        createAccountButton = new JButton();
        submitButton = new JButton();
        passwordField = new JPasswordField();
        usernameField = new JTextField();

    }


    private void setUpListeners(Window window) {
        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPanel.setVisible(false);
                new CreateAccountScene(window);
            }
        });

        submitButton.addActionListener(new ActionListener() {
            String uname = usernameField.getText();
            char[] pword = passwordField.getPassword();

            //Implement logic that checks if the username entered exists in our database and if the password stored in the database matches to the username as well
            @Override
            public void actionPerformed(ActionEvent e) {
                loginPanel.setVisible(false);
                new GameLibraryScene(window);
            }
        });
    }

    }

}
