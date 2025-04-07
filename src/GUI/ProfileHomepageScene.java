package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static GUI.Window.CURRENT_AVATAR;
import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ProfileHomepageScene extends Scene {

    // TODO remove magic numbers :(
    // TODO as profile if char limit for names

    private JPanel profileHomepagePanel;
    private JButton profileImage;
    private JTextField userNameField;
    private JFrame avatarSelectWindow;
    private JTextField bioTextField;
    private JTextArea bioTextArea;
    private JTextField playerStatsTextField;
    private JPanel playerStatsPanel;
    private JScrollPane playerStatsScrollPane;

    private JButton settingButton;
    private JButton socialButton;
    private JButton profileButton;
    private JButton gameLibraryButton;

    public ProfileHomepageScene() {
        initializeComponents();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        profileHomepagePanel = new JPanel();
        profileHomepagePanel.setBounds(0, 0, this.getWidth(), this.getHeight());
        profileHomepagePanel.setBackground(CustomColor.BLUE_2);
        profileHomepagePanel.setLayout(null);
        this.getWidth();

        profileImage = new JButton();
        profileImage.setBounds((int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getHeight() * 0.02), (int) (profileHomepagePanel.getWidth() * 0.15), (int) (profileHomepagePanel.getWidth() * 0.15));
        profileImage.setFocusable(false);
        profileImage.setName("profileButton");

        ImageIcon resizedAvatar = new ImageIcon(CURRENT_AVATAR.getImage().getScaledInstance(profileImage.getWidth(), profileImage.getWidth(), Image.SCALE_SMOOTH));
        profileImage.setIcon(resizedAvatar);


        userNameField = new JTextField();
        userNameField.setBounds((int) (profileHomepagePanel.getWidth() * 0.07 + profileImage.getWidth()), (int) (profileHomepagePanel.getHeight() * 0.02 + profileImage.getHeight() - profileHomepagePanel.getHeight() * 0.10), (int) (profileHomepagePanel.getWidth() * 0.33), (int) (profileHomepagePanel.getHeight() * 0.10));
        userNameField.setBackground(CustomColor.BLUE_2);
        userNameField.setForeground(CustomColor.LIGHTGREEN);
        userNameField.setBorder(null);
        userNameField.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (userNameField.getHeight() * 0.65))); // TODO choose and set the font
        userNameField.setText("Current User"); // TODO track current user
        userNameField.setFocusable(false);

        bioTextField = new JTextField();
        bioTextField.setBounds((int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getHeight() * 0.05 + profileImage.getHeight()), (int) (profileHomepagePanel.getWidth() * 0.25), (int) (profileHomepagePanel.getHeight() * 0.07));
        bioTextField.setBackground(CustomColor.BLUE_2);
        bioTextField.setForeground(CustomColor.LIGHTGREEN);
        bioTextField.setFont(new Font("Comic Sans MS", Font.BOLD, (int) (bioTextField.getHeight() * 0.60))); // TODO choose and set the font
        bioTextField.setBorder(null);
        bioTextField.setText("Bio");
        bioTextField.setFocusable(false);

        bioTextArea = new JTextArea();
        bioTextArea.setBounds((int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getHeight() * 0.40), (int) (profileHomepagePanel.getWidth() * 0.50), (int) (profileHomepagePanel.getHeight() * 0.50));
        bioTextArea.setLineWrap(true);
        bioTextArea.setBackground(CustomColor.BLUE_1);
        bioTextArea.setForeground(CustomColor.LIGHTGREEN);
        bioTextArea.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (bioTextField.getHeight() * 0.50))); // TODO choose and set the font
        bioTextArea.setText(getBio());

        playerStatsTextField = new JTextField();
        playerStatsTextField.setBounds((int) (profileHomepagePanel.getWidth() * 0.60), (int) (profileHomepagePanel.getHeight() * 0.05 + profileImage.getHeight()), (int) (profileHomepagePanel.getWidth() * 0.25), (int) (profileHomepagePanel.getHeight() * 0.07));
        playerStatsTextField.setBackground(CustomColor.BLUE_2);
        playerStatsTextField.setForeground(CustomColor.LIGHTGREEN);
        playerStatsTextField.setFont(new Font("Comic Sans MS", Font.BOLD, (int) (playerStatsTextField.getHeight() * 0.60))); // TODO choose and set the font
        playerStatsTextField.setBorder(null);
        playerStatsTextField.setText("Game Stats");
        playerStatsTextField.setFocusable(false);

        double playerStatsPanelHeight = 1000; // TODO temp
        playerStatsPanel = new JPanel();
        playerStatsPanel.setBackground(CustomColor.BLUE_1);
        playerStatsPanel.setLayout(null);
        playerStatsPanel.setPreferredSize(new Dimension(0, (int) playerStatsPanelHeight));

        playerStatsScrollPane = new JScrollPane(playerStatsPanel);
        playerStatsScrollPane.setBorder(null);
        playerStatsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        playerStatsScrollPane.setBounds((int) (profileHomepagePanel.getWidth() * 0.60), (int) (profileHomepagePanel.getHeight() * 0.40), (int) (profileHomepagePanel.getWidth() * 0.35), (int) (profileHomepagePanel.getHeight() * 0.50));
        editUIComponents(playerStatsScrollPane);

        settingButton = new JButton();
        settingButton.setBounds((int) (profileHomepagePanel.getWidth() * 0.925), (int) (profileHomepagePanel.getHeight() * 0.025), (int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getWidth() * 0.05));
        ImageIcon settingButtonImage = new ImageIcon("src/GUI/images/SettingButton.png");
        ImageIcon resizedSettingButtonImage = new ImageIcon(settingButtonImage.getImage().getScaledInstance(settingButton.getWidth(), settingButton.getHeight(), Image.SCALE_SMOOTH));
        settingButton.setIcon(resizedSettingButtonImage);

        socialButton = new JButton();
        socialButton.setBounds((int) (profileHomepagePanel.getWidth() * 0.87), (int) (profileHomepagePanel.getHeight() * 0.025), (int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getWidth() * 0.05));
        ImageIcon socialButtonImage = new ImageIcon("src/GUI/images/SocialButton.png");
        ImageIcon resizedSocialButtonImage = new ImageIcon(socialButtonImage.getImage().getScaledInstance(socialButton.getWidth(), socialButton.getHeight(), Image.SCALE_SMOOTH));
        socialButton.setIcon(resizedSocialButtonImage);

        profileButton = new JButton();
        profileButton.setBounds((int) (profileHomepagePanel.getWidth() * 0.815), (int) (profileHomepagePanel.getHeight() * 0.025), (int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getWidth() * 0.05));
        ImageIcon profileButtonImage = new ImageIcon("src/GUI/images/ProfileButton.png");
        ImageIcon resizedProfileButtonImage = new ImageIcon(profileButtonImage.getImage().getScaledInstance(profileButton.getWidth(), profileButton.getHeight(), Image.SCALE_SMOOTH));
        profileButton.setIcon(resizedProfileButtonImage);
        profileButton.setBorder(BorderFactory.createLineBorder(CustomColor.WHITE_2, 3));

        gameLibraryButton = new JButton();
        gameLibraryButton.setBounds((int) (profileHomepagePanel.getWidth() * 0.760), (int) (profileHomepagePanel.getHeight() * 0.025), (int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getWidth() * 0.05));
        ImageIcon gameLibraryButtonImage = new ImageIcon("src/GUI/images/GameLibraryButton.png");
        ImageIcon resizedGameLibraryButtonImage = new ImageIcon(gameLibraryButtonImage.getImage().getScaledInstance(gameLibraryButton.getWidth(), gameLibraryButton.getHeight(), Image.SCALE_SMOOTH));
        gameLibraryButton.setIcon(resizedGameLibraryButtonImage);


        profileHomepagePanel.add(settingButton);
        profileHomepagePanel.add(socialButton);
        profileHomepagePanel.add(profileButton);
        profileHomepagePanel.add(gameLibraryButton);

        profileHomepagePanel.add(playerStatsTextField);
        profileHomepagePanel.add(playerStatsScrollPane);
        profileHomepagePanel.add(bioTextField);
        profileHomepagePanel.add(bioTextArea);
        profileHomepagePanel.add(userNameField);
        profileHomepagePanel.add(profileImage);
        this.add(profileHomepagePanel);


    }

    private String getBio() { // TODO replace with networking
        return "This is my bio. :O";
    }

    @Override
    protected void setupListeners() {
        settingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (avatarSelectWindow != null) {
//                    avatarSelectWindow.dispose();
//                }
//
//                profileHomepagePanel.setVisible(false);
//                new ProfileSettingsScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_SETTINGS);
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (avatarSelectWindow != null) {
//                    avatarSelectWindow.dispose();
//                }
//
//                profileHomepagePanel.setVisible(false);
//                new ProfileSocialScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_SOCIAL);
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (avatarSelectWindow != null) {
//                    avatarSelectWindow.dispose();
//                }
//
//                profileHomepagePanel.setVisible(false);
//                new ProfileHomepageScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_HOME);
            }
        });

        gameLibraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (avatarSelectWindow != null) {
//                    avatarSelectWindow.dispose();
//                }
//
//                profileHomepagePanel.setVisible(false);
//                new GameLibraryScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.GAME_LIBRARY);
            }
        });


        profileImage.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
                setupAvatarSelectWindow();
                new AvatarSelectScene(avatarSelectWindow, profileImage);
            }
        });
    }

    @Override
    protected void resizeComponents() {

    }

    private void setupAvatarSelectWindow() {
        avatarSelectWindow = new JFrame();
        avatarSelectWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        avatarSelectWindow.setBounds((int) (this.getWidth() * 0.25), (int) (this.getHeight() * 0.25), (int) (this.getWidth() * 0.5), (int) (this.getHeight() * 0.5));
        avatarSelectWindow.setTitle("Avatar Select");
        avatarSelectWindow.setResizable(false);
        avatarSelectWindow.setVisible(true);
        avatarSelectWindow.requestFocusInWindow();
    }



    /**
     * Replaces built in scrollbar with custom one.
     */
    private JScrollPane editUIComponents(JScrollPane scrollPane) {
        // TODO make it so it passes in a pane and then returns it rather than individually editing each pane
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (scrollPane.getWidth() * 0.03);
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                // Remove the bottom button of scroll panel
                return setButtonSizeZero();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                // Remove the top button of scroll panel
                return setButtonSizeZero();
            }

            private JButton setButtonSizeZero() {
                // Set the button size to 0 so it essentially dne
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                return button;
            }
        });
        return scrollPane;
    }

}
