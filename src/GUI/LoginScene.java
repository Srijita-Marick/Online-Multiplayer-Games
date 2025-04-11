package GUI;

import networking.Client;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Map;

public class LoginScene extends Scene {
    public static final String BACKGROUND_IMG = "resources/images/backgrounds/LoginBG.png";
    private static final Color DARK_BLUE = new Color(0, 51, 102);
    private static final Font MONOSPACE_FONT = new Font("Monospaced", Font.PLAIN, 14);
    private static final Font MONOSPACE_BOLD = new Font("Monospaced", Font.BOLD, 36);
    private static final Font MONOSPACE_TITLE = new Font("Monospaced", Font.BOLD, 36);

    private final JPanel loginPanel;
    private final JPanel divLoginPanel;
    private final JLabel loginTitle;
    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final JButton submitButton;
    private final JLabel createAccountLabel;
    private final JButton createAccountButton;
    private final ImageIcon backgroundImage;

    public LoginScene(App app) {
        super(app);
        backgroundImage = new ImageIcon(BACKGROUND_IMG);

        // Main panel with background image
        loginPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage.getImage(), 0, 0, getWidth(), getHeight(), this);
            }
        };
        loginPanel.setBackground(new Color(0, 0, 0, 0));

        // Rounded translucent panel
        divLoginPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 180)); // Less transparent than CreateAccountScene
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                g2.setColor(DARK_BLUE);
                g2.setStroke(new BasicStroke(3));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 40, 40);
                g2.dispose();
            }
        };
        divLoginPanel.setLayout(new BoxLayout(divLoginPanel, BoxLayout.PAGE_AXIS));
        divLoginPanel.setOpaque(false);
        divLoginPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Title
        loginTitle = new JLabel("LOGIN");
        loginTitle.setFont(MONOSPACE_TITLE);
        loginTitle.setForeground(DARK_BLUE);
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Form fields
        usernameField = createRetroTextField("Username");
        passwordField = createRetroPasswordField("Password");

        // Submit Button
        submitButton = new JButton("Login") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(DARK_BLUE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(Color.WHITE);
                g2.setFont(MONOSPACE_FONT.deriveFont(Font.BOLD));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(200, 40);
            }
        };
        submitButton.setContentAreaFilled(false);
        submitButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        submitButton.setFocusPainted(false);
        submitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create Account link and button
        createAccountLabel = new JLabel("Don't have an account?");
        createAccountLabel.setFont(MONOSPACE_FONT);
        createAccountLabel.setForeground(DARK_BLUE);
        createAccountLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        createAccountButton = new JButton("Create Account") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(DARK_BLUE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(Color.WHITE);
                g2.setFont(MONOSPACE_FONT.deriveFont(Font.BOLD));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(200, 40);
            }
        };
        createAccountButton.setContentAreaFilled(false);
        createAccountButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        createAccountButton.setFocusPainted(false);
        createAccountButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        createAccountButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Layout components
        Box verticalBox = Box.createVerticalBox();
        verticalBox.add(Box.createVerticalStrut(20));
        verticalBox.add(loginTitle);
        verticalBox.add(Box.createVerticalStrut(30));
        verticalBox.add(usernameField);
        verticalBox.add(Box.createVerticalStrut(15));
        verticalBox.add(passwordField);
        verticalBox.add(Box.createVerticalStrut(30));
        verticalBox.add(submitButton);
        verticalBox.add(Box.createVerticalStrut(15));
        verticalBox.add(createAccountLabel);
        verticalBox.add(Box.createVerticalStrut(5));
        verticalBox.add(createAccountButton);

        divLoginPanel.add(verticalBox);

        // Position the panel below OMG heading (200px from top)
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weighty = 1;
        gbc.insets = new Insets(200, 0, 0, 0); // 200px top margin
        loginPanel.add(divLoginPanel, gbc);

        this.add(loginPanel);
        setupListeners();
    }

    private JTextField createRetroTextField(String placeholder) {
        JTextField field = new JTextField(placeholder) {
            @Override
            protected void paintComponent(Graphics g) {
                if (!getText().isEmpty() && !getText().equals(placeholder)) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(255, 255, 255, 200));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                    g2.setColor(Color.BLACK);
                    g2.setFont(getFont());
                    FontMetrics fm = g2.getFontMetrics();
                    Insets insets = getInsets();
                    int x = insets.left;
                    int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                    g2.drawString(getText(), x, y);
                    g2.dispose();
                } else {
                    super.paintComponent(g);
                }
            }
        };
        field.setPreferredSize(new Dimension(300, 40));
        field.setMaximumSize(new Dimension(300, 40));
        field.setOpaque(false);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_BLUE, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setForeground(Color.BLACK);
        field.setFont(MONOSPACE_FONT);
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        setupFieldPlaceholder(field, placeholder);
        return field;
    }

    private JPasswordField createRetroPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField(placeholder) {
            @Override
            protected void paintComponent(Graphics g) {
                if (getPassword().length > 0 && !String.valueOf(getPassword()).equals(placeholder)) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(255, 255, 255, 200));
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                    g2.setColor(Color.BLACK);
                    g2.setFont(getFont());
                    FontMetrics fm = g2.getFontMetrics();
                    Insets insets = getInsets();
                    int x = insets.left;
                    int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                    if (getEchoChar() == 0) {
                        g2.drawString(String.valueOf(getPassword()), x, y);
                    } else {
                        g2.drawString(new String(new char[getPassword().length]).replace("\0", "•"), x, y);
                    }
                    g2.dispose();
                } else {
                    super.paintComponent(g);
                }
            }
        };
        field.setPreferredSize(new Dimension(300, 40));
        field.setMaximumSize(new Dimension(300, 40));
        field.setOpaque(false);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DARK_BLUE, 2),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        field.setForeground(Color.BLACK);
        field.setFont(MONOSPACE_FONT);
        field.setEchoChar((char)0);
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        setupPasswordFieldPlaceholder(field, placeholder);
        return field;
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
                    field.setEchoChar('•');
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
    }

    @Override
    protected void initializeComponents() {
        // Already initialized in constructor
    }

    @Override
    protected void setupListeners() {
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    login();
                }
            }
        });

        usernameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    login();
                }
            }
        });

        createAccountButton.addActionListener(e -> showScene(App.CREATE_ACCOUNT));

        submitButton.addActionListener(e -> login());
    }

    private void login() {
        final String uname = usernameField.getText();
        char[] pword = passwordField.getPassword();
        final String password = String.valueOf(pword);

        if (client.userLogin(uname, password)) {
            getApp().initScenes();
            showScene(App.GAME_LIBRARY);
        } else {
            JOptionPane.showMessageDialog(null, "Login Failed", null, JOptionPane.INFORMATION_MESSAGE);
        }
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
        // Not needed for this implementation
    }
}