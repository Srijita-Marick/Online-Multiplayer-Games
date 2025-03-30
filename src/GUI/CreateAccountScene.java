package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Represents the account creation screen where new users can register.
 * Includes fields for name, username, email, password, and password confirmation.
 * Uses a retro ocean color theme.
 */
public class CreateAccountScene extends Scene {
    private JPanel createAccountPanel;
    private JLabel titleLabel;
    private JTextField nameField;
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton createAccountButton;
    private JButton backButton;

    // Retro Ocean color palette
    private static final Color LIGHT_SEAFOAM = new Color(193, 214, 172); // #c1d6ac
    private static final Color MEDIUM_TEAL = new Color(103, 158, 133);  // #679e85
    private static final Color DARK_TEAL = new Color(54, 119, 131);     // #367783
    private static final Color NAVY_BLUE = new Color(5, 25, 47);        // #05192f

    /**
     * Base constructor
     *
     * @param window: the window to add swing elements to
     */
    public CreateAccountScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }

    /**
     * Initializes the base information of components
     *
     * @param window: the window to add swing elements to
     */
    private void initializeComponents(Window window) {
        createAccountPanel = new JPanel();
        createAccountPanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        createAccountPanel.setBackground(NAVY_BLUE);
        createAccountPanel.setLayout(null);

        // Title Label
        titleLabel = new JLabel("CREATE ACCOUNT", SwingConstants.CENTER);
        titleLabel.setBounds(0, (int)(window.getHeight() * 0.1), window.getWidth(), 50);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(LIGHT_SEAFOAM);

        // Calculate field dimensions and positions
        int fieldWidth = (int)(window.getWidth() * 0.6);
        int fieldHeight = 40;
        int startY = (int)(window.getHeight() * 0.25);
        int spacing = 60;

        // Name Field
        nameField = createTextField("Full Name", (window.getWidth() - fieldWidth)/2, startY, fieldWidth, fieldHeight);
        startY += spacing;

        // Username Field
        usernameField = createTextField("Username", (window.getWidth() - fieldWidth)/2, startY, fieldWidth, fieldHeight);
        startY += spacing;

        // Email Field
        emailField = createTextField("Email", (window.getWidth() - fieldWidth)/2, startY, fieldWidth, fieldHeight);
        startY += spacing;

        // Password Field
        passwordField = createPasswordField("Password", (window.getWidth() - fieldWidth)/2, startY, fieldWidth, fieldHeight);
        startY += spacing;

        // Confirm Password Field
        confirmPasswordField = createPasswordField("Confirm Password", (window.getWidth() - fieldWidth)/2, startY, fieldWidth, fieldHeight);
        startY += spacing + 20;

        // Create Account Button
        createAccountButton = new JButton("CREATE ACCOUNT");
        createAccountButton.setBounds((window.getWidth() - fieldWidth)/2, startY, fieldWidth, fieldHeight);
        createAccountButton.setBackground(MEDIUM_TEAL);
        createAccountButton.setForeground(Color.BLACK);
        createAccountButton.setFont(new Font("Arial", Font.BOLD, 18));
        createAccountButton.setFocusable(false);
        createAccountButton.setBorder(BorderFactory.createLineBorder(DARK_TEAL, 2));

        // Back Button
        backButton = new JButton("BACK");
        backButton.setBounds(20, 20, 100, 40);
        backButton.setBackground(DARK_TEAL);
        backButton.setForeground(LIGHT_SEAFOAM);
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));
        backButton.setFocusable(false);
        backButton.setBorder(BorderFactory.createLineBorder(MEDIUM_TEAL, 1));

        // Add components to panel
        createAccountPanel.add(titleLabel);
        createAccountPanel.add(nameField);
        createAccountPanel.add(usernameField);
        createAccountPanel.add(emailField);
        createAccountPanel.add(passwordField);
        createAccountPanel.add(confirmPasswordField);
        createAccountPanel.add(createAccountButton);
        createAccountPanel.add(backButton);

        window.add(createAccountPanel);
    }

    /**
     * Creates a styled text field with placeholder text
     */
    private JTextField createTextField(String placeholder, int x, int y, int width, int height) {
        JTextField field = new JTextField(placeholder);
        field.setBounds(x, y, width, height);
        field.setBackground(LIGHT_SEAFOAM);
        field.setForeground(Color.GRAY);
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_TEAL, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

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

        return field;
    }

    /**
     * Creates a styled password field with placeholder text
     */
    private JPasswordField createPasswordField(String placeholder, int x, int y, int width, int height) {
        JPasswordField field = new JPasswordField(placeholder);
        field.setBounds(x, y, width, height);
        field.setBackground(LIGHT_SEAFOAM);
        field.setForeground(Color.GRAY);
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_TEAL, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setEchoChar((char)0); // Show plain text initially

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
                    field.setEchoChar((char)0);
                }
            }
        });

        return field;
    }

    /**
     * Adds specific listeners to certain swing items
     *
     * @param window: the window to add listeners to
     */
    private void setupListeners(Window window) {
        createAccountButton.addActionListener(e -> {
            // TODO: Add account creation logic
            System.out.println("Create Account button clicked");

            // Validate fields
            if (validateFields()) {
                // TODO: Proceed with account creation
                JOptionPane.showMessageDialog(window, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        backButton.addActionListener(e -> {
            System.out.println("Back button clicked");
            // TODO: Return to previous screen
        });
    }

    /**
     * Validates all input fields
     * @return true if all fields are valid, false otherwise
     */
    private boolean validateFields() {
        // Check if any field still has placeholder text
        if (nameField.getText().equals("Full Name") || nameField.getText().isEmpty()) {
            showError("Please enter your full name");
            return false;
        }

        if (usernameField.getText().equals("Username") || usernameField.getText().isEmpty()) {
            showError("Please enter a username");
            return false;
        }

        if (emailField.getText().equals("Email") || emailField.getText().isEmpty()) {
            showError("Please enter your email");
            return false;
        }

        if (String.valueOf(passwordField.getPassword()).equals("Password") || passwordField.getPassword().length == 0) {
            showError("Please enter a password");
            return false;
        }

        if (String.valueOf(confirmPasswordField.getPassword()).equals("Confirm Password") ||
                confirmPasswordField.getPassword().length == 0) {
            showError("Please confirm your password");
            return false;
        }

        // Check if passwords match
        if (!String.valueOf(passwordField.getPassword()).equals(String.valueOf(confirmPasswordField.getPassword()))) {
            showError("Passwords do not match");
            return false;
        }

        // Check if email is valid format (simple check)
        if (!emailField.getText().contains("@") || !emailField.getText().contains(".")) {
            showError("Please enter a valid email address");
            return false;
        }

        return true;
    }

    /**
     * Shows an error message dialog
     * @param message The error message to display
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(createAccountPanel, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // TEMPORARY TEST METHOD (put at bottom of class)
    public static void main(String[] args) {
        JFrame testFrame = new JFrame();
        testFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        testFrame.setSize(800, 600);

        // Create a dummy Window adapter
        Window testWindow = new Window(testFrame) {
            @Override public void add(Component comp) {
                testFrame.getContentPane().add(comp);
            }
            @Override public int getWidth() { return testFrame.getWidth(); }
            @Override public int getHeight() { return testFrame.getHeight(); }
        };

        new CreateAccountScene(testWindow);
        testFrame.setVisible(true);
    }
}