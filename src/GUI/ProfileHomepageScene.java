package GUI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ProfileHomepageScene extends Scene {
    private JPanel statsPanel = new JPanel();
    private JTextField statsField = new JTextField();
    private JPanel statsEntriesPanel = new JPanel();
    private JScrollPane statsScrollPane = new JScrollPane();

    private JPanel personalizedPanel = new JPanel();

    private JPanel titlePanel = new JPanel();
    private JButton avatarButton = new JButton();
    private JTextField usernameField = new JTextField();

    private JPanel profileBioPanel = new JPanel();
    private JTextField bioTextField = new JTextField();
    private JTextArea bioTextArea = new JTextArea();

    private JFrame avatarSelectWindow;

    public ProfileHomepageScene() {
        initializeComponents();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));

        initializeMenuButtons();
        homepageButton.setBorder(new LineBorder(CustomColor.DARK_BLUE_2, 3));

        personalizedPanel.setLayout(new BorderLayout());

        titlePanel.setLayout(new FlowLayout());
        titlePanel.setBackground(CustomColor.BLUE_2);

        int buttonSize = (int) (this.getHeight() * 0.17);

        avatarButton = createButton("AvatarSelect", buttonSize, buttonSize);

        usernameField.setText("Username");
        usernameField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        usernameField.setFocusable(false);
        usernameField.setBorder(null);
        usernameField.setForeground(CustomColor.GREEN_1);
        usernameField.setBackground(CustomColor.BLUE_2);

        titlePanel.add(avatarButton);
        titlePanel.add(usernameField);

        bioTextField.setText("Bio");
        bioTextField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        bioTextField.setFocusable(false);
        bioTextField.setBorder(null);
        bioTextField.setForeground(CustomColor.GREEN_1);
        bioTextField.setBackground(CustomColor.BLUE_2);

        bioTextArea.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.02)));
        bioTextArea.setText("My Bio...");
        bioTextArea.setForeground(CustomColor.GREEN_2);
        bioTextArea.setBackground(CustomColor.WHITE_1);

        profileBioPanel.setLayout(new BorderLayout());
        profileBioPanel.add(bioTextArea, BorderLayout.CENTER);
        profileBioPanel.add(bioTextField, BorderLayout.NORTH);

        personalizedPanel.add(titlePanel, BorderLayout.NORTH);
        personalizedPanel.add(profileBioPanel);


        statsPanel.setBackground(CustomColor.BLUE_2);//TODO
        statsPanel.setLayout(new BorderLayout());
        statsPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), 0, (int) (this.getWidth() * 0.02)));

        statsField.setText("Stats");
        statsField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        statsField.setFocusable(false);
        statsField.setBorder(null);
        statsField.setForeground(CustomColor.GREEN_2);
        statsField.setBackground(CustomColor.BLUE_2);

        statsEntriesPanel.setBackground(CustomColor.BLUE_1);
        statsEntriesPanel.setLayout(new GridLayout(0, 3, (int) (this.getWidth() * 0.01), (int) (this.getWidth() * 0.01)));
        statsEntriesPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.01), (int) (this.getHeight() * 0.02), 0));

        statsScrollPane = new JScrollPane(statsEntriesPanel);
        statsScrollPane.setBackground(CustomColor.BLUE_2);
        statsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        statsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        statsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIComponents();

        statsPanel.add(statsField, BorderLayout.NORTH);
        statsPanel.add(statsScrollPane, BorderLayout.CENTER);

        add(buttonPanel, BorderLayout.NORTH);
        add(personalizedPanel, BorderLayout.WEST);
        add(statsPanel, BorderLayout.CENTER);
    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void assignImages() {
        try {
            addMenuButtonImages();

            avatarButton.setIcon(getButtonImage("avatars/GreenSnorkelAvatar.png", avatarButton.getWidth(), avatarButton.getHeight()));

        } catch (Exception e) {
            System.out.println(e);
        }
    }


    /**
     * Adds specific listeners to certain swing items
     */
    @Override
    protected void setupListeners() {
        setupMenuButtonListeners();

        libraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
            }
        });

        homepageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
            }
        });

        avatarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
                setupAvatarSelectWindow();
                new AvatarSelectScene(avatarSelectWindow);
            }
        });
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

    /*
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


     */
/*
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


*/
    /**
     * Replaces built in scrollbar with custom one.
     */
    /*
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
*/

    private void editUIComponents() {
        statsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        statsScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        statsScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                // Remove the bottom button of scroll bar
                return setButtonSizeZero();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                // Remove the top button of scroll bar
                return setButtonSizeZero();
            }

            private JButton setButtonSizeZero() {
                // Set the button size to 0 so it essentially dne
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                return button;
            }
        });
    }
}
