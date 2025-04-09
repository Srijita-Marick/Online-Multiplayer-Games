package GUI;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;


public class LoginScene extends Scene {

    private JPanel loginPanel;  //Jpanel for the background image layer
    private JPanel divLoginPanel;       //JPanel for the login square on the login scene
    private JPanel divUserInfoPanel;    //JPanel for the Username label and field and password label and field
    private JLabel loginTitle;      // the title of the login scene
    private JButton createAccountButton;        //Button to create an account
    private JButton submitButton;       //Button to submit the login information
    private JPasswordField passwordField;       //Password field for the password
    private JFrame forgotPasswordPopup;     //JFrame for the popup when forgot password is clicked

    private JTextField usernameField;       //Username field for the username
    private JLabel labelToCreateAccount;        //the create account text
    private int width = 1000;
    private int height = 1000;
    private JLabel usernameLabel;       // label for username
    private JLabel passwordLabel;       //label for password
    private ImageIcon backgroundImage;         //Background image for the login scene

    private JLabel forgotPassword;      //label for forgot password

    private JPanel forgotPasswordPanel;     //JPanel for the forgotPassword popup
    /**
     * This is the constructor for the login scene. It creates the login page and displays all the components of the login page.
     * @param window
     */
    public LoginScene(Window window) {
        //Image is AI generated using ChatGPT
        backgroundImage = new ImageIcon("src/GUI/images/backgroundImageLogin.png");       //setting the background image

        //Custom JPanel for Background Image
        loginPanel = new JPanel(new GridBagLayout()) {
            //Override the paintComponent method of the JPanel in order to draw the background image of our program
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int x = (window.getWidth() - backgroundImage.getIconWidth()) / 2;   //setting the x position of the image on the window
                int y = (window.getHeight() - backgroundImage.getIconHeight()) / 2; //setting the y position of the image on the window
                g.drawImage(backgroundImage.getImage(), x, y, backgroundImage.getIconWidth(), backgroundImage.getIconHeight(), this); //placing the image at the position (x,y) and setting the height and width of the image
            }
        };
        loginPanel.setBackground(CustomColor.DARK_BLUE_2);

//        loginPanel.setBounds(0, 0, width, height); // Set full window size
        divLoginPanel = new JPanel(new BorderLayout());


        createDivUserInfoPanel(window, divLoginPanel);




        submitButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if(!checkIfTextFieldEmpty(usernameField, "Username", "Please enter your username", window)) return;
                if(!checkIfPasswordFieldEmpty(passwordField, window)) return;
                final String uname = usernameField.getText();
                char[] pword = passwordField.getPassword();
                final String password = String.valueOf(pword);

                // TODO Implementation of user authentication login method returns boolean. If true go to next scene which is game library scene but if not give an error message.
                //variable would be returned which is a boolean. If the variable is true then go the next scene else print an error message and ask the user to try signing in again.

                loginPanel.setVisible(false);
                new GameLibraryScene(window);


            }
        });



        loginPanel.add(divLoginPanel); //add the divloginPanel to the loginPanel
        window.add(loginPanel);     //add the loginPanel to the window
//        window.setVisible(true);
        loginPanel.revalidate();
        loginPanel.repaint();
    }

    /**
     * This method creates a text field with Username text displayed inside the field
     * @param placeholder
     * @return
     */
    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField(placeholder);
        field.setForeground(Color.GRAY);
        field.setPreferredSize(new Dimension(300, 30));
        field.setMaximumSize(new Dimension(300, 30));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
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
     * This method creates a password field with Password text displayed inside the field
     * @param placeholder  text to be displayed in field
     * @return  the password field to be displayed
     */
    private JPasswordField createPasswordField(String placeholder) {
        JPasswordField field = new JPasswordField(placeholder);
        field.setPreferredSize(new Dimension(300,30));
        field.setMaximumSize(new Dimension(300,30));
        field.setFont(new Font("Arial", Font.PLAIN, 16));
        field.setForeground(Color.GRAY);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3),
                BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        field.setEchoChar((char)0);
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
     * This method creates the divUserInfoPanel which is the panel that contains all the information to be placed inside the login box in the login scene
     * @param window    //the window being displayed
     * @param divLoginPanel //the panel that would contain the login box
     */
    private void createDivUserInfoPanel(Window window, JPanel divLoginPanel){
        divLoginPanel.setLayout(new BoxLayout( divLoginPanel,BoxLayout.PAGE_AXIS));


        divUserInfoPanel = new JPanel();

        loginTitle = new JLabel("LOGIN");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 50));
        loginTitle.setForeground(CustomColor.WHITE_2);
        loginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Serif", Font.PLAIN,25));
        usernameLabel.setForeground(CustomColor.WHITE_2);
        usernameLabel.setBorder(BorderFactory.createEmptyBorder(0,25,0,0));


        usernameField = createTextField(("Username"));


        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Serif", Font.PLAIN,25));
        passwordLabel.setForeground(CustomColor.WHITE_2);
        passwordLabel.setBorder(BorderFactory.createEmptyBorder(0,25,0,0));

        passwordField = createPasswordField("Password");

        String text = "<html>Don't have an account?, <a href=''>Create Account</a></html>";
        labelToCreateAccount = new JLabel(text);
        labelToCreateAccount.setCursor(new Cursor(Cursor.HAND_CURSOR));

        labelToCreateAccount.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                loginPanel.setVisible(false);
                new CreateAccountScene(window);
            }
        });
        labelToCreateAccount.setFont(new Font("Arial", Font.PLAIN, 15));
        labelToCreateAccount.setForeground(CustomColor.WHITE_2);

        submitButton = new JButton("Login");
        submitButton.setFont(new Font ("Arial", Font.PLAIN, 20));
        submitButton.setPreferredSize(new Dimension(100, 30));
        submitButton.setMaximumSize(new Dimension(100, 30));
        submitButton.setBackground(CustomColor.BLUE_1);
        submitButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));

        forgotPassword = new JLabel("<html><a href=''>Forgot Password?</a></html>");
        forgotPassword.setFont(new Font ("Arial", Font.PLAIN, 15));
        forgotPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));

        forgotPassword.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (forgotPasswordPopup != null) {
                    forgotPasswordPopup.dispose();
                }

                forgotPasswordPopup = new JFrame();
                forgotPasswordPopup.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                forgotPasswordPopup.setBounds((int) (window.getWidth() * 0.25), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.35), (int) (window.getHeight() * 0.35));
                forgotPasswordPopup.setTitle("Password Recovery");
                forgotPasswordPopup.setResizable(false);
                forgotPasswordPopup.setVisible(true);

                forgotPasswordPanel = setForgotPasswordPopup(forgotPasswordPopup);
                forgotPasswordPopup.add(forgotPasswordPanel);
                forgotPasswordPopup.requestFocusInWindow();

            }
        });




        width = Math.min(loginPanel.getWidth(), window.getWidth());
        height = Math.min(loginPanel.getHeight(), window.getHeight());

        int divWidth = width /2;
        int divHeight = height/2 ;

        int centreX = width /2;
        int centreY = height /2;


        divLoginPanel.setBounds(centreX - divWidth/2, centreY - divHeight/2, divWidth, divHeight); // Fixed position and size
        divLoginPanel.setBackground(CustomColor.BLUE_2);
        divLoginPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK,3));

        divUserInfoPanel.setBackground(CustomColor.BLUE_2);

        divLoginPanel.add(loginTitle);
        divLoginPanel.add(Box.createRigidArea(new Dimension(0, 10))); // 20px vertical space

        Box verticalLoginTitleBox = Box.createVerticalBox();
        verticalLoginTitleBox.add(loginTitle);
        verticalLoginTitleBox.add(Box.createVerticalStrut(10));


        Box verticalUsernameBox = Box.createVerticalBox();
        verticalUsernameBox.add(usernameLabel);
        verticalUsernameBox.add(usernameField);
        verticalUsernameBox.add(Box.createVerticalStrut(10));
        verticalUsernameBox.setBorder(BorderFactory.createEmptyBorder(0,75,0,0));

        Box verticalPasswordBox = Box.createVerticalBox();
        verticalPasswordBox.add(passwordLabel);
        verticalPasswordBox.add(passwordField);
        verticalPasswordBox.add(Box.createVerticalStrut(10));
        verticalPasswordBox.setBorder(BorderFactory.createEmptyBorder(0,75,0,0));

        Box submitBox = Box.createVerticalBox();
        submitBox.add(submitButton);
        submitBox.add(Box.createVerticalStrut(10));
        submitBox.setBorder(BorderFactory.createEmptyBorder(0,95,0,0));


        Box verticalBox = Box.createVerticalBox();
        verticalBox.setBorder(BorderFactory.createEmptyBorder(0,50,0,0));


        verticalBox.add(verticalUsernameBox);
        verticalBox.add(verticalPasswordBox);
        verticalBox.add(submitBox);
        verticalBox.add(Box.createVerticalStrut(10));
        verticalBox.add(forgotPassword);
        verticalBox.add(labelToCreateAccount);

        divUserInfoPanel.add(verticalBox);

        divLoginPanel.add(verticalLoginTitleBox, BorderLayout.CENTER);
        divLoginPanel.add(divUserInfoPanel);
    }

    private JPanel setForgotPasswordPopup(JFrame forgotPasswordPopup){
        //Setting up label that contains the text to be displayed at the top of the popup
        JLabel Info = new JLabel("Enter your username to get reset code sent to your associated email");
        Info.setFont(new Font("Arial", Font.PLAIN, 15));
        Info.setForeground(CustomColor.WHITE_2);
        Info.setBorder(BorderFactory.createEmptyBorder(20,0,10,0));
        Info. setAlignmentX(Component.CENTER_ALIGNMENT);

        //Setting up the text field for the username
        usernameField = createTextField("Username");
        usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Setting up the submit button the user clicks after entering the username
        Box submitButtonBox = Box.createVerticalBox();
        JButton submitButton = new JButton("Submit");
        submitButton.setBorder(BorderFactory.createEmptyBorder(10,0,20,0));
        submitButton.setFont(new Font ("Arial", Font.PLAIN, 20));
        submitButton.setPreferredSize(new Dimension(100, 30));
        submitButton.setMaximumSize(new Dimension(100, 30));
        submitButton.setBackground(CustomColor.BLUE_1);
        submitButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButtonBox.add(submitButton);
        submitButtonBox.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

        //Setting up the panel that would be added to the popup which would contain all the components
        JPanel forgotPasswordPanel = new JPanel();
        forgotPasswordPanel.setLayout(new BoxLayout(forgotPasswordPanel, BoxLayout.Y_AXIS));
        forgotPasswordPanel.setBackground(CustomColor.BLUE_2);

        forgotPasswordPanel.add(Info);
        forgotPasswordPanel.add(usernameField);
        forgotPasswordPanel.add(submitButtonBox);

        Box codeFieldBox = Box.createVerticalBox();
        JTextField codeField = createTextField("Code");
        codeField.setAlignmentX(Component.CENTER_ALIGNMENT);
        codeFieldBox.add(codeField);
        codeFieldBox.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

        Box codeSubmitButtonBox = Box.createVerticalBox();
        JButton codeSubmitButton = new JButton("Submit Code");
        codeSubmitButton.setFont(new Font ("Arial", Font.PLAIN, 20));
        codeSubmitButton.setPreferredSize(new Dimension(100,30));
        codeSubmitButton.setBackground(CustomColor.BLUE_1);
        codeSubmitButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));
        codeSubmitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        codeSubmitButtonBox.add(codeSubmitButton);
        codeSubmitButtonBox.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!checkIfTextFieldEmpty(usernameField, "Username", "Please enter your username", forgotPasswordPopup)) return;
                //TODO: add code to send the reset code to the email associated with the username
                forgotPasswordPanel.add(codeFieldBox);
                forgotPasswordPanel.add(codeSubmitButtonBox);
                forgotPasswordPanel.revalidate();
                forgotPasswordPanel.repaint();

                //TODO: add code to validate the email input by the user
            }
        });

        Box newPasswordFieldBox = Box.createVerticalBox();
        JPasswordField newPasswordField = createPasswordField("New Password");
        newPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        newPasswordFieldBox.add(newPasswordField);
        newPasswordFieldBox.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

        Box confirmNewPasswordFieldBox = Box.createVerticalBox();
        JPasswordField confirmNewPasswordField = createPasswordField("Confirm New Password");
        confirmNewPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmNewPasswordFieldBox.add(confirmNewPasswordField);
        confirmNewPasswordFieldBox.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

        JButton newPasswordSubmitButton = new JButton("Submit");
        Box newPasswordSubmitBox = Box.createVerticalBox();
        newPasswordSubmitButton.setBorder(BorderFactory.createEmptyBorder(10,0,20,0));
        newPasswordSubmitButton.setFont(new Font ("Arial", Font.PLAIN, 20));
        newPasswordSubmitButton.setPreferredSize(new Dimension(100, 30));
        newPasswordSubmitButton.setMaximumSize(new Dimension(100, 30));
        newPasswordSubmitButton.setBackground(CustomColor.BLUE_1);
        newPasswordSubmitButton.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));
        newPasswordSubmitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        newPasswordSubmitBox.add(newPasswordSubmitButton);
        newPasswordSubmitBox.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));

        codeSubmitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!checkIfTextFieldEmpty(codeField, "Code", "Please enter the code sent to your email", forgotPasswordPopup)) return;
                forgotPasswordPanel.remove(Info);
                forgotPasswordPanel.remove(usernameField);
                forgotPasswordPanel.remove(submitButtonBox);
                forgotPasswordPanel.remove(codeFieldBox);
                forgotPasswordPanel.remove(codeSubmitButtonBox);

                forgotPasswordPanel.add(newPasswordFieldBox);
                forgotPasswordPanel.add(confirmNewPasswordFieldBox);
                forgotPasswordPanel.add(newPasswordSubmitBox);
                forgotPasswordPanel.revalidate();
                forgotPasswordPanel.repaint();

                //TODO: add code to store the new password and then user is sent back to login page to re-login
            }
        });

        newPasswordSubmitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!checkIfPasswordFieldEmpty(newPasswordField, forgotPasswordPopup)) return;
                if(!checkIfPasswordFieldEmpty(confirmNewPasswordField, forgotPasswordPopup)) return;
                forgotPasswordPopup.dispose();
            }
        });


        return forgotPasswordPanel;
    }
    private boolean checkIfTextFieldEmpty(JTextField field, String placeholder, String message, Component parent){
        String text = field.getText();
        if (text.isEmpty() || text.equals(placeholder)) {
            JOptionPane.showMessageDialog(parent, message, "Missing Input", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    private boolean checkIfPasswordFieldEmpty(JPasswordField field, Component parent){
        char[] password = field.getPassword();
        if(password.length ==0 || String.valueOf(password).equals("Password") || String.valueOf(password).equals("Confirm New Password")) {
            JOptionPane.showMessageDialog(parent, "Please enter your password", "Missing Input", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }


}

