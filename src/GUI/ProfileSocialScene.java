package GUI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ProfileSocialScene extends Scene {
    private JPanel topPanel = new JPanel();

    private JPanel searchPlayersPanel = new JPanel();
    private JButton searchPlayersButton = new JButton();

    private JPanel friendsPanel = new JPanel();
    private JTextField friendsField = new JTextField();
    private JPanel friendsEntriesPanel = new JPanel();
    private JScrollPane friendsScrollPane = new JScrollPane();

    private JFrame playerSearchWindow;


    public ProfileSocialScene() {
        initializeComponents();
        setupListeners();
    }



    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));

        initializeMenuButtons();
        socialButton.setBorder(new LineBorder(CustomColor.DARK_BLUE_2, 3));

        friendsPanel.setLayout(new BorderLayout());

        friendsField.setText("Friends");
        friendsField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        friendsField.setFocusable(false);
        friendsField.setBorder(null);
        friendsField.setForeground(CustomColor.GREEN_2);
        friendsField.setBackground(CustomColor.BLUE_2);

        friendsEntriesPanel.setBackground(CustomColor.BLUE_1);
        friendsEntriesPanel.setLayout(new GridLayout(0, 3, (int) (this.getWidth() * 0.01), (int) (this.getWidth() * 0.01)));
        friendsEntriesPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.01), (int) (this.getHeight() * 0.02), 0));

        friendsScrollPane = new JScrollPane(friendsEntriesPanel);
        friendsScrollPane.setBackground(CustomColor.BLUE_2);
        friendsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        friendsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        friendsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIComponents();

        friendsPanel.add(friendsField, BorderLayout.NORTH);
        friendsPanel.add(friendsScrollPane, BorderLayout.CENTER);


        topPanel.setLayout(new GridLayout(0, 2));

        searchPlayersPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        searchPlayersPanel.setBackground(CustomColor.BLUE_2);

        int buttonSize = (int) (this.getHeight() * 0.0925);

        searchPlayersButton = createButton("ProfileSearchPlayerButton", buttonSize, buttonSize);

        searchPlayersPanel.add(searchPlayersButton);

        topPanel.add(searchPlayersPanel);
        topPanel.add(buttonPanel);

        add(topPanel, BorderLayout.NORTH);
        add(friendsPanel, BorderLayout.CENTER);
    }

    @Override
    protected void assignImages() {
        try {
            addMenuButtonImages();

            searchPlayersButton.setIcon(getButtonImage(searchPlayersButton.getName() + ".png", searchPlayersButton.getWidth(), searchPlayersButton.getHeight()));

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    protected void resizeComponents() {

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
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }
            }
        });

        homepageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }
            }
        });


        searchPlayersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }
                setupPlayerSearchWindow();
                new PlayerSearchScene(playerSearchWindow);
            }
        });
    }

    private void setupPlayerSearchWindow() {
        playerSearchWindow = new JFrame();
        playerSearchWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        playerSearchWindow.setBounds((int) (this.getWidth() * 0.25), (int) (this.getHeight() * 0.25), (int) (this.getWidth() * 0.5), (int) (this.getHeight() * 0.5));
        playerSearchWindow.setTitle("Player Search");
        playerSearchWindow.setResizable(false);
        playerSearchWindow.setVisible(true);
        playerSearchWindow.requestFocusInWindow();
    }

    /**
     * Replaces built in scrollbar with custom one.
     */
    private void editUIComponents() {
        friendsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        friendsScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        friendsScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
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
        /*
        profileSocialPanel = new JPanel();
        profileSocialPanel.setBounds(0, 0, this.getWidth(), this.getHeight());
        profileSocialPanel.setBackground(CustomColor.BLUE_2);
        profileSocialPanel.setLayout(null);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/ProfileSearchPlayerButton.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (this.getWidth() * 0.05), (int) (this.getWidth() * 0.05), Image.SCALE_SMOOTH));
        lookUpPlayerButton = new JButton(resizedImage);
        lookUpPlayerButton.setBounds((int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));

        friendsTextField = new JTextField();
        friendsTextField.setBounds((int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getHeight() * 0.03 + lookUpPlayerButton.getHeight()), (int) (profileSocialPanel.getWidth() * 0.25), (int) (profileSocialPanel.getHeight() * 0.07));
        friendsTextField.setBackground(CustomColor.BLUE_2);
        friendsTextField.setForeground(CustomColor.LIGHTGREEN);
        friendsTextField.setFont(new Font("Comic Sans MS", Font.BOLD, (int) (friendsTextField.getHeight() * 0.60))); // TODO choose and set the font
        friendsTextField.setBorder(null);
        friendsTextField.setText("Friends");
        friendsTextField.setFocusable(false);

        friendSearchArea = new JTextField();
        friendSearchArea.setBounds((int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getHeight() * 0.20), (int) (profileSocialPanel.getWidth() * 0.40), (int) (profileSocialPanel.getHeight() * 0.05));
        friendSearchArea.setBackground(CustomColor.WHITE_1);
        friendSearchArea.setFont(new Font("", Font.PLAIN, (int) (friendSearchArea.getHeight() * 0.80))); // TODO choose and set the font
        friendSearchArea.setForeground(CustomColor.GRAY);
        friendSearchArea.setText("search username");

        int friendsPanelHeight = (int) ((profileSocialPanel.getHeight() * 0.625) * 0.13) * friendCount;
        friendsPanel = new JPanel();
        friendsPanel.setBackground(CustomColor.BLUE_1);
        friendsPanel.setLayout(null);
        friendsPanel.setPreferredSize(new Dimension(0, friendsPanelHeight));

        friendsScrollPane = new JScrollPane(friendsPanel);
        friendsScrollPane.setBorder(null);
        friendsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        friendsScrollPane.setBounds((int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getHeight() * 0.275), (int) (profileSocialPanel.getWidth() * 0.40), (int) (profileSocialPanel.getHeight() * 0.625));
        editUIComponents(friendsScrollPane);


        settingButton = new JButton();
        settingButton.setBounds((int) (profileSocialPanel.getWidth() * 0.925), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon settingButtonImage = new ImageIcon("src/GUI/images/SettingButton.png");
        ImageIcon resizedSettingButtonImage = new ImageIcon(settingButtonImage.getImage().getScaledInstance(settingButton.getWidth(), settingButton.getHeight(), Image.SCALE_SMOOTH));
        settingButton.setIcon(resizedSettingButtonImage);

        socialButton = new JButton();
        socialButton.setBounds((int) (profileSocialPanel.getWidth() * 0.87), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon socialButtonImage = new ImageIcon("src/GUI/images/SocialButton.png");
        ImageIcon resizedSocialButtonImage = new ImageIcon(socialButtonImage.getImage().getScaledInstance(socialButton.getWidth(), socialButton.getHeight(), Image.SCALE_SMOOTH));
        socialButton.setIcon(resizedSocialButtonImage);
        socialButton.setBorder(BorderFactory.createLineBorder(CustomColor.WHITE_2, 3));

        profileButton = new JButton();
        profileButton.setBounds((int) (profileSocialPanel.getWidth() * 0.815), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon profileButtonImage = new ImageIcon("src/GUI/images/ProfileButton.png");
        ImageIcon resizedProfileButtonImage = new ImageIcon(profileButtonImage.getImage().getScaledInstance(profileButton.getWidth(), profileButton.getHeight(), Image.SCALE_SMOOTH));
        profileButton.setIcon(resizedProfileButtonImage);


        gameLibraryButton = new JButton();
        gameLibraryButton.setBounds((int) (profileSocialPanel.getWidth() * 0.760), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon gameLibraryButtonImage = new ImageIcon("src/GUI/images/GameLibraryButton.png");
        ImageIcon resizedGameLibraryButtonImage = new ImageIcon(gameLibraryButtonImage.getImage().getScaledInstance(gameLibraryButton.getWidth(), gameLibraryButton.getHeight(), Image.SCALE_SMOOTH));
        gameLibraryButton.setIcon(resizedGameLibraryButtonImage);

        createPlayers(); // Temp

        profileSocialPanel.add(settingButton);
        profileSocialPanel.add(socialButton);
        profileSocialPanel.add(profileButton);
        profileSocialPanel.add(gameLibraryButton);

        profileSocialPanel.add(friendSearchArea);
        profileSocialPanel.add(friendsTextField);
        profileSocialPanel.add(friendsScrollPane);
        profileSocialPanel.add(lookUpPlayerButton);
        this.add(profileSocialPanel);

         */
/*
    @Override
    protected void setupListeners() {
        settingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (playerSearchWindow != null) {
//                    playerSearchWindow.dispose();
//                }
//
//                profileSocialPanel.setVisible(false);
//                new ProfileSettingsScene(); // TODO Temporary panel switch method remove later.
                showScene(App.PROFILE_SETTINGS);
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (playerSearchWindow != null) {
//                    playerSearchWindow.dispose();
//                }
//
//                profileSocialPanel.setVisible(false);
//                new ProfileSocialScene(); // TODO Temporary panel switch method remove later.
                showScene(App.PROFILE_SOCIAL);
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (playerSearchWindow != null) {
//                    playerSearchWindow.dispose();
//                }
//
//                profileSocialPanel.setVisible(false);
//                new ProfileHomepageScene(); // TODO Temporary panel switch method remove later.
                showScene(App.PROFILE_HOME);
            }
        });

        gameLibraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                if (playerSearchWindow != null) {
//                    playerSearchWindow.dispose();
//                }
//
//                profileSocialPanel.setVisible(false);
//                new GameLibraryScene(); // TODO Temporary panel switch method remove later.
                showScene(App.GAME_LIBRARY);
            }
        });

        friendSearchArea.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (friendSearchArea.getText().equals("search username")) {
                    friendSearchArea.setText("");
                    friendSearchArea.setForeground(Color.BLACK);
                }
            }
        });

        friendSearchArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    findPlayerSearchResults();
                }
            }
        });

        lookUpPlayerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }
                setupPlayerSearchWindow();
                new PlayerSearchScene(playerSearchWindow);
            }
        });
    }

    @Override
    protected void resizeComponents() {

    }

    private void setupPlayerSearchWindow() {
        playerSearchWindow = new JFrame();
        playerSearchWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        playerSearchWindow.setBounds((int) (getParent().getWidth() * 0.25), (int) (getParent().getHeight() * 0.25), (int) (getParent().getWidth() * 0.5), (int) (getParent().getHeight() * 0.5));
        playerSearchWindow.setTitle("Player Search");
        playerSearchWindow.setResizable(false);
        playerSearchWindow.setVisible(true);
        playerSearchWindow.requestFocusInWindow();
    }

    private void createPlayers() {
        for (int i = 0; i < friendCount; i++) {
            initializePlayerInfoPanel(i, "friend username " + i);
        }
    }


    private void findPlayerSearchResults() {
        String enteredText = friendSearchArea.getText();

        ArrayList<JPanel> visibleButtons = new ArrayList<>();

        for (JPanel friendPanel : friendInfoPanels) {
            if (!friendPanel.getName().toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                friendPanel.setVisible(false);
            } else {
                visibleButtons.add(friendPanel);
            }
        }

        System.out.println(visibleButtons.size());
        int friendsPanelHeight = (int) ((profileSocialPanel.getHeight() * 0.625) * 0.13) * visibleButtons.size();
        friendsPanel.setPreferredSize(new Dimension(0, friendsPanelHeight));
        displayPlayerInfoPanels(visibleButtons);

    }


    private void displayPlayerInfoPanels(ArrayList<JPanel> playersInfoPanels ) {
        for (int i = 0; i < playersInfoPanels.size(); i++) {
            playersInfoPanels.get(i).setLocation(0, (int) ((profileSocialPanel.getHeight() * 0.625) * 0.13) * i);
            playersInfoPanels.get(i).setVisible(true);
        }
    }


    private void initializePlayerInfoPanel(int playerCount, String username) {
        JPanel playerInfoPanel = new JPanel();
        playerInfoPanel.setLayout(null);
        playerInfoPanel.setBounds(0, (int) (friendsScrollPane.getHeight() * 0.13) * playerCount, friendsScrollPane.getWidth(), (int) (friendsScrollPane.getHeight() * 0.125));
        playerInfoPanel.setBackground(CustomColor.GREEN_2);
        playerInfoPanel.setName(username);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/FriendProfileImage.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (friendsScrollPane.getHeight() * 0.125), (int) (friendsScrollPane.getHeight() * 0.125), Image.SCALE_SMOOTH));

        JButton playerPFP = new JButton(resizedImage);
        playerPFP.setBounds(0, 0, (int) (friendsScrollPane.getHeight() * 0.125), (int) (friendsScrollPane.getHeight() * 0.125));
        playerPFP.setBorder(null);
        playerPFP.setFocusable(false);

        JTextField usernameTextField = new JTextField();
        usernameTextField.setBounds(playerPFP.getWidth(), 0, friendsScrollPane.getWidth() - playerPFP.getWidth() * 3 - (int) (friendsScrollPane.getWidth() * 0.02), playerPFP.getHeight());
        usernameTextField.setBackground(CustomColor.GREEN_2);
        usernameTextField.setForeground(Color.BLACK);
        usernameTextField.setBorder(null);
        usernameTextField.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (usernameTextField.getHeight() * 0.50))); // TODO choose and set the font
        usernameTextField.setText(username);
        usernameTextField.setHorizontalAlignment(SwingConstants.CENTER);
        usernameTextField.setFocusable(false);

        JButton challengeButton = new JButton();
        challengeButton.setBackground(CustomColor.GREEN);
        challengeButton.setBounds(usernameTextField.getWidth() + playerPFP.getWidth(), 0, playerPFP.getHeight(), playerPFP.getWidth());
        challengeButton.setFocusable(false);

        JButton blockButton = new JButton();
        blockButton.setBackground(CustomColor.RED);
        blockButton.setBounds(usernameTextField.getWidth() + playerPFP.getWidth() * 2, 0, playerPFP.getHeight(), playerPFP.getWidth());
        blockButton.setFocusable(false);

        playerInfoPanel.add(playerPFP);
        playerInfoPanel.add(usernameTextField);
        playerInfoPanel.add(challengeButton);
        playerInfoPanel.add(blockButton);

        friendInfoPanels.add(playerInfoPanel);
        friendsPanel.add(playerInfoPanel);
    }
    
*/
    /**
     * Replaces built in scrollbar with custom one.
     */
    /*
    private JScrollPane editUIComponents(JScrollPane scrollPane) {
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

}
