package GUI;

import networking.Client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


public class LoginScene extends Scene {
    public static final String BACKGROUND_IMG = "resources/images/backgrounds/LoginBG.png";

    private JPanel loginPanel;  //Jpanel for the background image layer
    private JPanel divLoginPanel;       //JPanel for the login square on the login scene
    private JPanel divUserInfoPanel;    //JPanel for the Username label and field and password label and field
    private JLabel loginTitle;      // the title of the login scene
    private JButton createAccountButton;        //Button to create an account
    private JButton submitButton;       //Button to submit the login information
    private JPasswordField passwordField;       //Password field for the password
    private JTextField usernameField;       //Username field for the username
    private JLabel labelToCreateAccount;        //the create account text
    private int width = 1000;
    private int height = 1000;
    private JLabel usernameLabel;       // label for username
    private JLabel passwordLabel;       //label for password
    private ImageIcon backgroundImage;         //Background image for the login scene


    /**
     * This is the constructor for the login scene. It creates the login page and displays all the components of the login page.
     */
    public LoginScene(App app) {
        super(app.getClient());
        backgroundImage = new ImageIcon(BACKGROUND_IMG);       //setting the background image

        //Custom JPanel for Background Image
        loginPanel = new JPanel(new GridBagLayout()) {
            //Override the paintComponent method of the JPanel in order to draw the background image of our program
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(backgroundImage.getImage(), 0, 0, getParent().getWidth(), getParent().getHeight(), this); //placing the image at the position (x,y) and setting the height and width of the image
            }
        };
        loginPanel.setBackground(CustomColor.DARK_BLUE_2);

//        loginPanel.setBounds(0, 0, width, height); // Set full window size
        divLoginPanel = new JPanel(new BorderLayout());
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


        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(300, 30));
        usernameField.setMaximumSize(new Dimension(300, 30));
        usernameField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 3)); // 3px black border



        passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Serif", Font.PLAIN,25));
        passwordLabel.setForeground(CustomColor.WHITE_2);
        passwordLabel.setBorder(BorderFactory.createEmptyBorder(0,25,0,0));

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(300, 30));
        passwordField.setMaximumSize(new Dimension(300, 30));
        passwordField.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1,3));

        labelToCreateAccount = new JLabel("If you don't have an account, click here to create one!");
        labelToCreateAccount.setFont(new Font("Arial", Font.PLAIN, 15));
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

        width = Math.min(loginPanel.getWidth(), width);
        height = Math.min(loginPanel.getHeight(), width);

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

        Box createAccountBox = Box.createVerticalBox();
        createAccountBox.add(createAccountButton);
        createAccountBox.add(Box.createVerticalStrut(10));
        createAccountBox.setBorder(BorderFactory.createEmptyBorder(0,95,0,0));

        Box verticalBox = Box.createVerticalBox();
        verticalBox.setBorder(BorderFactory.createEmptyBorder(0,50,0,0));


        verticalBox.add(verticalUsernameBox);
        verticalBox.add(verticalPasswordBox);
        verticalBox.add(submitBox);
        verticalBox.add(Box.createVerticalStrut(10));
        verticalBox.add(labelToCreateAccount);
        verticalBox.add(createAccountBox);

        divUserInfoPanel.add(verticalBox);

//        divUserInfoPanel.add(usernameLabel);
//        divUserInfoPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 5px vertical space
//        divUserInfoPanel.add(usernameField);
//        divUserInfoPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 20px vertical space
//        divUserInfoPanel.add(passwordLabel);
//        divUserInfoPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 5px vertical space
//        divUserInfoPanel.add(passwordField);
//        divUserInfoPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 20px vertical space
//        divUserInfoPanel.add(submitButton);
//        divUserInfoPanel.add(Box.createRigidArea(new Dimension(0, 20))); // 20px vertical space
//        divUserInfoPanel.add(labelToCreateAccount);
//        divUserInfoPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 5px vertical space
//        divUserInfoPanel.add(createAccountButton);


        divLoginPanel.add(verticalLoginTitleBox, BorderLayout.CENTER);
        divLoginPanel.add(divUserInfoPanel);
        loginPanel.add(divLoginPanel);
//        window.setSize(width, height);  // Set a fixed size
//        window.setResizable(false); // Optional: Prevent resizing
        this.add(loginPanel);
//        window.setVisible(true);
        loginPanel.revalidate();
        loginPanel.repaint();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        /*
        TODO: optional?
        to make code neater
         */
    }

    @Override
    protected void setupListeners() {
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && passwordField.isFocusOwner()) {
                    login();
                }
            }
        });

        usernameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && usernameField.isFocusOwner()) {
                    login();
                }
            }
        });

        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showScene(App.CREATE_ACCOUNT);
            }
        });

        submitButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                login();
            }
        });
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

    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void updateScene() {

    }
}
