package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CreateAccountScene extends Scene {
    private JPanel createAccountPanel;
    private JPanel divCreateAccountPanel;
    private JPanel divUserInfoPanel;
    private JLabel titleLabel;
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton createAccountButton;
    private JLabel loginLabel;
    private JButton loginButton;
    private ImageIcon backgroundImage;

    public CreateAccountScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }

    private void initializeComponents(Window window) {
        backgroundImage = new ImageIcon("src/GUI/images/Image_for_background_2.png");

        createAccountPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int x = (window.getWidth() - backgroundImage.getIconWidth()) / 2;
                int y = (window.getHeight() - backgroundImage.getIconHeight()) / 2;
                g.drawImage(backgroundImage.getImage(), x, y, backgroundImage.getIconWidth(), backgroundImage.getIconHeight(), this);
            }
        };
        createAccountPanel.setBackground(CustomColor.DARK_BLUE_2);

        divCreateAccountPanel = new JPanel();
        divCreateAccountPanel.setLayout(new BoxLayout(divCreateAccountPanel, BoxLayout.PAGE_AXIS));
        divCreateAccountPanel.setBackground(CustomColor.BLUE_2);
        divCreateAccountPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));

        divUserInfoPanel = new JPanel();
        divUserInfoPanel.setBackground(CustomColor.BLUE_2);

        titleLabel = new JLabel("CREATE ACCOUNT");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 50));
        titleLabel.setForeground(CustomColor.WHITE_2);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Serif", Font.PLAIN, 25));
        usernameLabel.setForeground(CustomColor.WHITE_2);

        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(300, 30));
        usernameField.setMaximumSize(new Dimension(300, 30));
        usernameField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setFont(new Font("Serif", Font.PLAIN, 25));
        emailLabel.setForeground(CustomColor.WHITE_2);

        emailField = new JTextField();
        emailField.setPreferredSize(new Dimension(300, 30));
        emailField.setMaximumSize(new Dimension(300, 30));
        emailField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Serif", Font.PLAIN, 25));
        passwordLabel.setForeground(CustomColor.WHITE_2);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(300, 30));
        passwordField.setMaximumSize(new Dimension(300, 30));
        passwordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        JLabel confirmPasswordLabel = new JLabel("Confirm Password");
        confirmPasswordLabel.setFont(new Font("Serif", Font.PLAIN, 25));
        confirmPasswordLabel.setForeground(CustomColor.WHITE_2);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setPreferredSize(new Dimension(300, 30));
        confirmPasswordField.setMaximumSize(new Dimension(300, 30));
        confirmPasswordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        createAccountButton = new JButton("Create Account");
        createAccountButton.setPreferredSize(new Dimension(150, 30));
        createAccountButton.setMaximumSize(new Dimension(150, 30));
        createAccountButton.setBackground(CustomColor.BLUE_1);
        createAccountButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        loginLabel = new JLabel("Already have an account? Log in");
        loginLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        loginLabel.setForeground(CustomColor.WHITE_2);

        loginButton = new JButton("Login");
        loginButton.setPreferredSize(new Dimension(100, 30));
        loginButton.setMaximumSize(new Dimension(100, 30));
        loginButton.setBackground(CustomColor.BLUE_1);
        loginButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        int width = Math.min(createAccountPanel.getWidth(), window.getWidth());
        int height = Math.min(createAccountPanel.getHeight(), window.getHeight());

        int divWidth = width / 2;
        int divHeight = height / 2;

        int centreX = width / 2;
        int centreY = height / 2;

        divCreateAccountPanel.setBounds(centreX - divWidth / 2, centreY - divHeight / 2, divWidth, divHeight);

        Box verticalTitleBox = Box.createVerticalBox();
        verticalTitleBox.add(titleLabel);
        verticalTitleBox.add(Box.createVerticalStrut(10));

        Box verticalUsernameBox = Box.createVerticalBox();
        verticalUsernameBox.add(usernameLabel);
        verticalUsernameBox.add(usernameField);
        verticalUsernameBox.add(Box.createVerticalStrut(10));
        verticalUsernameBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box verticalEmailBox = Box.createVerticalBox();
        verticalEmailBox.add(emailLabel);
        verticalEmailBox.add(emailField);
        verticalEmailBox.add(Box.createVerticalStrut(10));
        verticalEmailBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box verticalPasswordBox = Box.createVerticalBox();
        verticalPasswordBox.add(passwordLabel);
        verticalPasswordBox.add(passwordField);
        verticalPasswordBox.add(Box.createVerticalStrut(10));
        verticalPasswordBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box verticalConfirmPasswordBox = Box.createVerticalBox();
        verticalConfirmPasswordBox.add(confirmPasswordLabel);
        verticalConfirmPasswordBox.add(confirmPasswordField);
        verticalConfirmPasswordBox.add(Box.createVerticalStrut(10));
        verticalConfirmPasswordBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box createAccountBox = Box.createVerticalBox();
        createAccountBox.add(createAccountButton);
        createAccountBox.add(Box.createVerticalStrut(10));
        createAccountBox.setBorder(BorderFactory.createEmptyBorder(0, 95, 0, 0));

        Box loginBox = Box.createVerticalBox();
        loginBox.add(loginLabel);
        loginBox.add(Box.createVerticalStrut(5));
        loginBox.add(loginButton);
        loginBox.setBorder(BorderFactory.createEmptyBorder(0, 95, 0, 0));

        Box verticalBox = Box.createVerticalBox();
        verticalBox.setBorder(BorderFactory.createEmptyBorder(0, 50, 0, 0));
        verticalBox.add(verticalUsernameBox);
        verticalBox.add(verticalEmailBox);
        verticalBox.add(verticalPasswordBox);
        verticalBox.add(verticalConfirmPasswordBox);
        verticalBox.add(createAccountBox);
        verticalBox.add(Box.createVerticalStrut(10));
        verticalBox.add(loginBox);

        divUserInfoPanel.add(verticalBox);

        divCreateAccountPanel.add(verticalTitleBox, BorderLayout.CENTER);
        divCreateAccountPanel.add(divUserInfoPanel);
        createAccountPanel.add(divCreateAccountPanel);

        window.add(createAccountPanel);
        createAccountPanel.revalidate();
        createAccountPanel.repaint();
    }

    private void setupListeners(Window window) {
        createAccountButton.addActionListener(e -> {
            if (validateFields()) {
                showEmailVerificationDialog();
            }
        });

        loginButton.addActionListener(e -> {
            createAccountPanel.setVisible(false);
            new LoginScene(window);
        });
    }

    private boolean validateFields() {
        if (usernameField.getText().isEmpty()) {
            showError("Please enter a username");
            return false;
        }

        if (emailField.getText().isEmpty()) {
            showError("Please enter your email");
            return false;
        }

        if (passwordField.getPassword().length == 0) {
            showError("Please enter a password");
            return false;
        }

        if (confirmPasswordField.getPassword().length == 0) {
            showError("Please confirm your password");
            return false;
        }

        if (!String.valueOf(passwordField.getPassword()).equals(String.valueOf(confirmPasswordField.getPassword()))) {
            showError("Passwords do not match");
            return false;
        }

        if (!emailField.getText().contains("@") || !emailField.getText().contains(".")) {
            showError("Please enter a valid email address");
            return false;
        }

        return true;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(createAccountPanel, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showEmailVerificationDialog() {
        JDialog verificationDialog = new JDialog();
        verificationDialog.setTitle("Email Verification");
        verificationDialog.setSize(400, 200);
        verificationDialog.setLocationRelativeTo(null);
        verificationDialog.setModal(true);
        verificationDialog.setLayout(new BorderLayout());

        JPanel verificationPanel = new JPanel();
        verificationPanel.setLayout(new BoxLayout(verificationPanel, BoxLayout.Y_AXIS));
        verificationPanel.setBackground(CustomColor.BLUE_2);
        verificationPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel infoLabel = new JLabel("Please enter the verification code sent to your email:");
        infoLabel.setForeground(CustomColor.WHITE_2);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField codeField = new JTextField();
        codeField.setPreferredSize(new Dimension(200, 30));
        codeField.setMaximumSize(new Dimension(200, 30));
        codeField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));
        codeField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton verifyButton = new JButton("Verify");
        verifyButton.setPreferredSize(new Dimension(100, 30));
        verifyButton.setMaximumSize(new Dimension(100, 30));
        verifyButton.setBackground(CustomColor.BLUE_1);
        verifyButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));
        verifyButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        verificationPanel.add(infoLabel);
        verificationPanel.add(Box.createVerticalStrut(15));
        verificationPanel.add(codeField);
        verificationPanel.add(Box.createVerticalStrut(15));
        verificationPanel.add(verifyButton);

        verificationDialog.add(verificationPanel, BorderLayout.CENTER);

        verifyButton.addActionListener(e -> {
            verificationDialog.dispose();
            JOptionPane.showMessageDialog(createAccountPanel, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            createAccountPanel.setVisible(false);
            new LoginScene((Window) SwingUtilities.getWindowAncestor(createAccountPanel));
        });

        verificationDialog.setVisible(true);
    }
}