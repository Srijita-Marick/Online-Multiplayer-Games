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
    private int width = 1000;
    private int height = 1000;
    private JLabel usernameLabel;
    private JLabel passwordLabel;
    private ImageIcon backgroundImage;

    public LoginScene(Window window) {
        backgroundImage = new ImageIcon("src/GUI/images/Image_for_background_2.png");

        //Custom JPanel for Background Image
        loginPanel = new JPanel(null) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };

        loginPanel.setBounds(0, 0, width, height); // Set full window size
        divLoginPanel = new JPanel();
        divLoginPanel.setLayout(new BoxLayout( divLoginPanel,BoxLayout.PAGE_AXIS));


        loginTitle = new JLabel("LOGIN");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 50));
        loginTitle.setForeground(CustomColor.WHITE_2);
        loginTitle.setBorder(BorderFactory.createEmptyBorder(0,150,0,0));

        usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Serif", Font.PLAIN,25));
        usernameLabel.setForeground(CustomColor.WHITE_2);
        usernameLabel.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));


        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(400, 30));
        usernameField.setMaximumSize(new Dimension(400, 30));
        usernameField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3)); // 3px black border
        usernameField.setBounds(150,200,300,30);



        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Serif", Font.PLAIN,25));
        passwordLabel.setForeground(CustomColor.WHITE_2);
        passwordLabel.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(400, 30));
        passwordField.setMaximumSize(new Dimension(400, 30));
        passwordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));

        labelToCreateAccount = new JLabel("If you don't have an account, click here to create one!");
        labelToCreateAccount.setFont(new Font("Arial", Font.PLAIN, 15));
        labelToCreateAccount.setForeground(CustomColor.WHITE_2);
        passwordLabel.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));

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
        int divHeight = height/2 ;

        int centreX = width /2;
        int centreY = height /2;


        divLoginPanel.setBounds(centreX - divWidth/2, centreY - divHeight/2, divWidth, divHeight); // Fixed position and size
        divLoginPanel.setBackground(CustomColor.BLUE_2);
        divLoginPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,3));


        divLoginPanel.add(loginTitle);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 10))); // 20px vertical space
        divLoginPanel.add(usernameLabel);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 5px vertical space
        divLoginPanel.add(usernameField);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 20px vertical space
        divLoginPanel.add(passwordLabel);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 5px vertical space
        divLoginPanel.add(passwordField);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 20px vertical space
        divLoginPanel.add(submitButton);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 20px vertical space
        divLoginPanel.add(labelToCreateAccount);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 5px vertical space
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
