package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginScene extends Scene {

    private JPanel loginPanel;
    private JPanel divLoginPanel;
    private JButton createAccountButton;
    private JButton submitButton;
    private JPasswordField passwordField;
    private JTextField usernameField;

    private int width = 600;
    private int height = 800;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    public LoginScene(Window window) {
        loginPanel = new JPanel(null); // ⚡️ Using `null` layout to fully control sizing
        loginPanel.setBounds(0, 0, width, height); // Set full window size
        divLoginPanel = new JPanel(new GridBagLayout());
        usernameLabel = new JLabel("Username");
        usernameField = new JTextField();
        passwordLabel = new JLabel("Password");
        passwordField = new JPasswordField();
        createAccountButton = new JButton("Create Account");
        submitButton = new JButton("Submit");
        width = loginPanel.getWidth();
        height = loginPanel.getHeight();

        int divWidth = width /2;
        int divHeight = height/2;

        int centreX = width /2;
        int centreY = height /2;

        divLoginPanel.setBounds(centreX - (divHeight/2), centreY - (divWidth/2), divWidth, divHeight); // Fixed position and size
        divLoginPanel.setBackground(CustomColor.BLUE_2);

        divLoginPanel.add(usernameField);
        divLoginPanel.add(usernameLabel);
        divLoginPanel.add(passwordLabel);
        divLoginPanel.add(passwordField);
        divLoginPanel.add(createAccountButton);
        divLoginPanel.add(submitButton);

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
        loginPanel.add(divLoginPanel, BorderLayout.CENTER);
        window.setSize(800, 600);  // Set a fixed size
        window.setResizable(false); // Optional: Prevent resizing
        window.setLocationRelativeTo(null);
        window.add(loginPanel);
        window.setVisible(true);
        loginPanel.revalidate();
        loginPanel.repaint();
    }

}
