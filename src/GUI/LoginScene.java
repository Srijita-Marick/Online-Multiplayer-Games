package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginScene extends Scene {

    private JPanel loginPanel;
    private JPanel divLoginPanel;
    private JLabel loginTitle;
    private JButton createAccountButton;
    private JButton submitButton;
    private JPasswordField passwordField;
    private JTextField usernameField;
    private JLabel labelToCreateAccount;
    private int width = 800;
    private int height = 800;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    public LoginScene(Window window) {
        loginPanel = new JPanel(null); // ⚡️ Using `null` layout to fully control sizing
        loginPanel.setBounds(0, 0, width, height); // Set full window size
        divLoginPanel = new JPanel();
        divLoginPanel.setLayout(new BoxLayout( divLoginPanel,BoxLayout.PAGE_AXIS));
        divLoginPanel.setBorder(BorderFactory.createEmptyBorder(0,20,0,0));

        loginTitle = new JLabel("LOGIN");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 30));
        loginTitle.setForeground(CustomColor.WHITE_2);
        loginTitle.setBorder(BorderFactory.createEmptyBorder(0,140,0,0));

        usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(CustomColor.WHITE_2);

        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(300, 30));
        usernameField.setMaximumSize(new Dimension(300, 30));
        usernameField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3)); // 3px black border


        passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(CustomColor.WHITE_2);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(300, 30));
        passwordField.setMaximumSize(new Dimension(300, 30));
        passwordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));

        labelToCreateAccount = new JLabel("If you don't have an account, click here to create one!");
        labelToCreateAccount.setFont(new Font("Arial", Font.PLAIN, 14));
        labelToCreateAccount.setForeground(CustomColor.WHITE_2);

        createAccountButton = new JButton("Create Account");
        createAccountButton.setPreferredSize(new Dimension(100, 30));
        createAccountButton.setMaximumSize(new Dimension(100, 30));
        createAccountButton.setBackground(CustomColor.BLUE_1);
        createAccountButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));

        submitButton = new JButton("Submit");
        submitButton.setPreferredSize(new Dimension(100, 30));
        submitButton.setMaximumSize(new Dimension(100, 30));
        submitButton.setBackground(CustomColor.BLUE_1);
        submitButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));

        width = Math.min(loginPanel.getWidth(), window.getWidth());
        height = Math.min(loginPanel.getHeight(), window.getHeight());

        int divWidth = width /2;
        int divHeight = height/2;

        int centreX = width /2;
        int centreY = height /2;

        divLoginPanel.setBounds(centreX - divWidth/2, centreY - divHeight/2, divWidth, divHeight); // Fixed position and size
        divLoginPanel.setBackground(CustomColor.BLUE_2);

        divLoginPanel.add(loginTitle);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 10px vertical space
        divLoginPanel.add(usernameLabel);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 10px vertical space
        divLoginPanel.add(usernameField);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 10px vertical space
        divLoginPanel.add(passwordLabel);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 10px vertical space
        divLoginPanel.add(passwordField);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 10px vertical space
        divLoginPanel.add(submitButton);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 10px vertical space
        divLoginPanel.add(labelToCreateAccount);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 10px vertical space
        divLoginPanel.add(createAccountButton);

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
        loginPanel.add(divLoginPanel);
        window.setSize(width, height);  // Set a fixed size
        window.setResizable(false); // Optional: Prevent resizing
        window.add(loginPanel);
        window.setVisible(true);
        loginPanel.revalidate();
        loginPanel.repaint();
    }

}
