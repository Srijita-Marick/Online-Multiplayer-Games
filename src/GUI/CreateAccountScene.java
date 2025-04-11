package GUI;

import networking.Client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

public class CreateAccountScene extends Scene {
    public static final String BACKGROUND_IMG = "resources/images/backgrounds/LoginBG.png";

    private final JPanel createAccountPanel;
    private final JPanel divCreateAccountPanel;
    private final JPanel divUserInfoPanel;
    private final JLabel titleLabel;
    private final JTextField usernameField;
    private final JTextField emailField;
    private final JPasswordField passwordField;
    private final JPasswordField confirmPasswordField;
    private final JButton createAccountButton;
    private final JLabel loginLabel;
    private final ImageIcon backgroundImage;

    /**
     * This is the constructor for the create account scene. It creates the account creation page
     * and displays all the components.
     */
    public CreateAccountScene(Client client) {
        super(client);
        backgroundImage = new ImageIcon(BACKGROUND_IMG);

        createAccountPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage.getImage(), 0, 0, getParent().getWidth(), getParent().getHeight(), this);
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

        // Username Field with placeholder
        usernameField = new JTextField("Username");
        usernameField.setPreferredSize(new Dimension(300, 30));
        usernameField.setMaximumSize(new Dimension(300, 30));
        usernameField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));
        usernameField.setForeground(Color.GRAY);
        setupFieldPlaceholder(usernameField, "Username");

        // Email Field with placeholder
        emailField = new JTextField("Email");
        emailField.setPreferredSize(new Dimension(300, 30));
        emailField.setMaximumSize(new Dimension(300, 30));
        emailField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));
        emailField.setForeground(Color.GRAY);
        setupFieldPlaceholder(emailField, "Email");

        // Password Field with placeholder
        passwordField = new JPasswordField("Password");
        passwordField.setPreferredSize(new Dimension(300, 30));
        passwordField.setMaximumSize(new Dimension(300, 30));
        passwordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));
        passwordField.setForeground(Color.GRAY);
        passwordField.setEchoChar((char)0); // Show text initially
        setupPasswordFieldPlaceholder(passwordField, "Password");

        // Confirm Password Field with placeholder
        confirmPasswordField = new JPasswordField("Confirm Password");
        confirmPasswordField.setPreferredSize(new Dimension(300, 30));
        confirmPasswordField.setMaximumSize(new Dimension(300, 30));
        confirmPasswordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));
        confirmPasswordField.setForeground(Color.GRAY);
        confirmPasswordField.setEchoChar((char)0); // Show text initially
        setupPasswordFieldPlaceholder(confirmPasswordField, "Confirm Password");

        createAccountButton = new JButton("Create Account");
        createAccountButton.setPreferredSize(new Dimension(150, 30));
        createAccountButton.setMaximumSize(new Dimension(150, 30));
        createAccountButton.setBackground(CustomColor.BLUE_1);
        createAccountButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3));

        // Create hyperlink-style login label
        loginLabel = new JLabel("Already have an account? Log in");
        loginLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        loginLabel.setForeground(CustomColor.WHITE_2);

        // Make "Log in" part look like a hyperlink
        Font font = loginLabel.getFont();
        Map<TextAttribute, Object> attributes = new HashMap<>(font.getAttributes());
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        loginLabel.setFont(font.deriveFont(attributes));
        loginLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        int width = 1000;
        int height = 1000;
        int divWidth = width / 2;
        int divHeight = height / 2;
        int centreX = width / 2;
        int centreY = height / 2;

        divCreateAccountPanel.setBounds(centreX - divWidth / 2, centreY - divHeight / 2, divWidth, divHeight);

        Box verticalTitleBox = Box.createVerticalBox();
        verticalTitleBox.add(titleLabel);
        verticalTitleBox.add(Box.createVerticalStrut(10));

        Box verticalUsernameBox = Box.createVerticalBox();
        verticalUsernameBox.add(usernameField);
        verticalUsernameBox.add(Box.createVerticalStrut(20));
        verticalUsernameBox.setBorder(BorderFactory.createEmptyBorder(20, 75, 0, 0));

        Box verticalEmailBox = Box.createVerticalBox();
        verticalEmailBox.add(emailField);
        verticalEmailBox.add(Box.createVerticalStrut(20));
        verticalEmailBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box verticalPasswordBox = Box.createVerticalBox();
        verticalPasswordBox.add(passwordField);
        verticalPasswordBox.add(Box.createVerticalStrut(20));
        verticalPasswordBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box verticalConfirmPasswordBox = Box.createVerticalBox();
        verticalConfirmPasswordBox.add(confirmPasswordField);
        verticalConfirmPasswordBox.add(Box.createVerticalStrut(20));
        verticalConfirmPasswordBox.setBorder(BorderFactory.createEmptyBorder(0, 75, 0, 0));

        Box createAccountBox = Box.createVerticalBox();
        createAccountBox.add(createAccountButton);
        createAccountBox.add(Box.createVerticalStrut(20));
        createAccountBox.setBorder(BorderFactory.createEmptyBorder(0, 95, 0, 0));

        Box loginBox = Box.createVerticalBox();
        loginBox.add(loginLabel);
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

        this.add(createAccountPanel);
        createAccountPanel.revalidate();
        createAccountPanel.repaint();

        // Setup listeners
        setupListeners();
    }

    private void setupFieldPlaceholder(JTextField field, String placeholder) {
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                }
            }
        });
    }

    private void setupPasswordFieldPlaceholder(JPasswordField field, String placeholder) {
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(field.getPassword()).equals(placeholder)) {
                    field.setText("");
                    field.setForeground(Color.BLACK);
                    field.setEchoChar('•'); // Show bullets when typing
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (field.getPassword().length == 0) {
                    field.setForeground(Color.GRAY);
                    field.setText(placeholder);
                    field.setEchoChar((char)0); // Show plain text for placeholder
                }
            }
        });
    }

    @Override
    protected void setupListeners() {
        createAccountButton.addActionListener(e -> {
            if (validateFields()) {
                showEmailVerificationDialog();
            }
        });

        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showScene(App.LOGIN);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                loginLabel.setForeground(CustomColor.BLUE_1);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                loginLabel.setForeground(CustomColor.WHITE_2);
            }
        });
    }

    private boolean validateFields() {
        if (usernameField.getText().isEmpty() || usernameField.getText().equals("Username")) {
            showError("Please enter a username");
            return false;
        }

        if (emailField.getText().isEmpty() || emailField.getText().equals("Email")) {
            showError("Please enter your email");
            return false;
        }

        String password = String.valueOf(passwordField.getPassword());
        if (password.isEmpty() || password.equals("Password")) {
            showError("Please enter a password");
            return false;
        }

        String confirmPassword = String.valueOf(confirmPasswordField.getPassword());
        if (confirmPassword.isEmpty() || confirmPassword.equals("Confirm Password")) {
            showError("Please confirm your password");
            return false;
        }

        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match");
            return false;
        }

        if (!emailField.getText().contains("@") || !emailField.getText().contains(".")) {
            showError("Please enter a valid email address");
            return false;
        }

        if (!client.userRegister(emailField.getText(), password, usernameField.getText(), confirmPassword)) {
            // TODO add error
            showError("userRegister fail");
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
            if (client.verifySignup(codeField.getText(),emailField.getText(), String.valueOf(passwordField.getPassword()), usernameField.getText(), String.valueOf(confirmPasswordField.getPassword()))) {
                JOptionPane.showMessageDialog(createAccountPanel, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                showScene(App.LOGIN);
            } else {
                // TODO add show error
            }
            verificationDialog.dispose();
        });

        verificationDialog.setVisible(true);
    }

    @Override
    protected void initializeComponents() {
        // Method implemented in constructor
    }

    @Override
    protected void assignImages() {
        // Not needed for this implementation
    }

    @Override
    protected void resizeComponents() {
        // Not needed for this implementation
    }

    @Override
    protected void updateScene() {

    }
}