package GUI;

import match_making.MatchChallenge;
import networking.Client;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

/**
 * Displays UI components for a players social page.
 */
public class ProfileSocialScene extends Scene {
    private JPanel topPanel = new JPanel();

    private JPanel searchPlayersPanel = new JPanel();
    private JButton searchPlayersButton = new JButton();

    private JPanel friendsPanel = new JPanel();
    private JTextField friendsField = new JTextField();
    private JPanel friendsEntriesPanel = new JPanel();
    private JScrollPane friendsScrollPane = new JScrollPane();
    private JPanel innerFriendsPanel = new JPanel();
    private JTextField friendSearchField = new JTextField();

    private JPanel notificationsPanel = new JPanel();
    private JScrollPane notificationsScrollPane = new JScrollPane();
    private JPanel notificationsChallengeEntriesPanel = new JPanel();
    private JPanel innerNotificationsPanel = new JPanel();
    private JPanel scrollBoxsPanel = new JPanel();
    private JTextField notificationsField = new JTextField();

    private JFrame playerSearchWindow;

    private ArrayList<String> players = new ArrayList<>(); // Temp
    private ArrayList<String> friends = new ArrayList<>(); // Temp

    public ProfileSocialScene(Client client) {
        super(client);
        initializeComponents();
        setupListeners();
    }

    /**
     * Initializes the base information of components
     */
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
        friendsEntriesPanel.setLayout(new GridBagLayout());

        friendsScrollPane = new JScrollPane(friendsEntriesPanel);
        friendsScrollPane.setBackground(CustomColor.BLUE_2);
        friendsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        friendsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        friendsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIScrollPane(friendsScrollPane);

        friendsPanel.add(friendSearchField, BorderLayout.NORTH);
        friendsPanel.add(friendsScrollPane, BorderLayout.CENTER);


        topPanel.setLayout(new GridLayout(0, 2));

        searchPlayersPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        searchPlayersPanel.setBackground(CustomColor.BLUE_2);

        int buttonSize = (int) (this.getHeight() * 0.0925);

        searchPlayersButton = createButton("ProfileSearchPlayerButton", buttonSize, buttonSize);

        searchPlayersPanel.add(searchPlayersButton);

        topPanel.add(searchPlayersPanel);
        topPanel.add(buttonPanel);

        friendSearchField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.028)));
        friendSearchField.setText("search");
        friendSearchField.setBackground(CustomColor.WHITE_1);
        friendSearchField.setForeground(CustomColor.GRAY);

        notificationsField.setText("Notifications");
        notificationsField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        notificationsField.setFocusable(false);
        notificationsField.setBorder(null);
        notificationsField.setForeground(CustomColor.GREEN_2);
        notificationsField.setBackground(CustomColor.BLUE_2);

        notificationsChallengeEntriesPanel.setBackground(CustomColor.BLUE_1);
        notificationsChallengeEntriesPanel.setLayout(new GridBagLayout());

        notificationsScrollPane = new JScrollPane(notificationsChallengeEntriesPanel);
        notificationsScrollPane.setBackground(CustomColor.BLUE_2);
        notificationsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        notificationsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        notificationsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIScrollPane(notificationsScrollPane);

        notificationsPanel.setLayout(new BorderLayout());
        notificationsPanel.setBackground(CustomColor.BLUE_2);
        notificationsPanel.add(notificationsField, BorderLayout.NORTH);
        notificationsPanel.add(notificationsScrollPane, BorderLayout.CENTER);

        innerNotificationsPanel.setLayout(new BorderLayout());
        innerFriendsPanel.setLayout(new BorderLayout());
        innerFriendsPanel.add(friendsField, BorderLayout.NORTH);
        innerFriendsPanel.add(friendsPanel, BorderLayout.CENTER);

        scrollBoxsPanel.setLayout(new GridLayout(0, 2, 0, (int) (this.getWidth() * 0.005)));
        scrollBoxsPanel.add(innerFriendsPanel);
        scrollBoxsPanel.add(notificationsPanel);

        //createFriendInfoPanels(players); // TODO
        //createFriendNotificationPanels();

        displayChallengeEntries();

        add(topPanel, BorderLayout.NORTH);
        add(scrollBoxsPanel, BorderLayout.CENTER);
    }

    public void displayChallengeEntries() {
        int i = 0;

        // Loop through challenges
        // replace people with all the challenges a player currently has

        for (MatchChallenge challenge : client.getChallenges()) { //TODO Loop through challenges
            JPanel playerInfoPanel = new JPanel();
            playerInfoPanel.setLayout(new GridBagLayout());
            playerInfoPanel.setBackground(CustomColor.BLUE_1);
            playerInfoPanel.setBorder(BorderFactory.createEmptyBorder(1,0, 1, 0));


            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.BOTH;
            gbc.weighty = 0;

            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 0;

            int buttonSize = (int) (this.getWidth() * 0.04);

            JButton playerAvatar = new JButton();
            playerAvatar.setPreferredSize(new Dimension(buttonSize, buttonSize));
            playerAvatar.setIcon(getButtonImage("ProfileButton.png", buttonSize, buttonSize)); // TODO Integration replace ProfileButton.png with getAvatar
            playerInfoPanel.add(playerAvatar, gbc);

            gbc.gridx = 1;
            gbc.weightx = 1;

            JTextField usernameField = new JTextField();
            usernameField.setText(challenge.getChallenged()); // TODO: Integration replace with player name
            usernameField.setFocusable(false);
            usernameField.setBackground(CustomColor.BLUE_2);
            usernameField.setForeground(CustomColor.GREEN_2);
            usernameField.setHorizontalAlignment(JTextField.CENTER);
            usernameField.setBorder(null);
            usernameField.setFont(new Font("", Font.PLAIN, (int) (this.getWidth() * 0.015)));
            playerInfoPanel.add(usernameField, gbc);

            gbc.gridx = 2;
            gbc.weightx = 0;

            JButton declineChallengeButton = new JButton();
            declineChallengeButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            declineChallengeButton.setIcon(getButtonImage("DeclineButton.png", buttonSize, buttonSize));
            declineChallengeButton.setName("DeclineChallengeButton");
            playerInfoPanel.add(declineChallengeButton, gbc);

            declineChallengeButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (playerSearchWindow != null) {
                        playerSearchWindow.dispose();
                    }

                    // TODO Decline challenge method missing in client.

                }
            });

            gbc.gridx = 3;
            gbc.weightx = 0;

            JButton acceptChallengeButton = new JButton();
            acceptChallengeButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            acceptChallengeButton.setIcon(getButtonImage("AcceptButton.png", buttonSize, buttonSize));
            acceptChallengeButton.setName("AcceptChallengeButton");
            playerInfoPanel.add(acceptChallengeButton, gbc);
            acceptChallengeButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (playerSearchWindow != null) {
                        playerSearchWindow.dispose();
                    }
                    client.acceptChallenge(challenge);

                }
            });

            gbc.gridy = i;
            gbc.weightx = 1;
            gbc.weighty = 0;

            notificationsChallengeEntriesPanel.add(playerInfoPanel, gbc);
            i++;
        }

    }


    /**
     * Create a panel for each player that is a friend.
     * @param people a list of players that are friends.
     */
//    public void createFriendInfoPanels(ArrayList<String> people) {
//        int i = 0;
//
//        for (String player : people) {
//            JPanel playerInfoPanel = new JPanel();
//            playerInfoPanel.setLayout(new GridBagLayout());
//            playerInfoPanel.setBackground(CustomColor.BLUE_1);
//            playerInfoPanel.setBorder(BorderFactory.createEmptyBorder(1,0, 1, 0));
//
//
//            GridBagConstraints gbc = new GridBagConstraints();
//            gbc.fill = GridBagConstraints.BOTH;
//            gbc.weighty = 0;
//
//            gbc.gridx = 0;
//            gbc.gridy = 0;
//            gbc.weightx = 0;
//
//            int buttonSize = (int) (this.getWidth() * 0.04);
//
//            JButton playerAvatar = new JButton();
//            playerAvatar.setPreferredSize(new Dimension(buttonSize, buttonSize));
//            playerAvatar.setIcon(getButtonImage("ProfileButton.png", buttonSize, buttonSize)); // TODO Integration replace ProfileButton.png with getAvatar
//            playerInfoPanel.add(playerAvatar, gbc);
//
//            gbc.gridx = 1;
//            gbc.weightx = 1;
//
//            JTextField usernameField = new JTextField();
//            usernameField.setText(player); // TODO: Integration replace with player name
//            usernameField.setFocusable(false);
//            usernameField.setBackground(CustomColor.BLUE_2);
//            usernameField.setForeground(CustomColor.GREEN_2);
//            usernameField.setHorizontalAlignment(JTextField.CENTER);
//            usernameField.setBorder(null);
//            usernameField.setFont(new Font("", Font.PLAIN, (int) (this.getWidth() * 0.015)));
//            playerInfoPanel.add(usernameField, gbc);
//
//            gbc.gridx = 2;
//            gbc.weightx = 0;
//
//            JButton removeFriendButton = new JButton();
//            removeFriendButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
//            removeFriendButton.setIcon(getButtonImage("RemoveFriendButton.png", buttonSize, buttonSize));
//            playerInfoPanel.add(removeFriendButton, gbc);
//
//            gbc.gridx = 3;
//            gbc.weightx = 0;
//
//            JButton challengeButton = new JButton();
//            challengeButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
//            challengeButton.setIcon(getButtonImage("ChallengePlayerButton.png", buttonSize, buttonSize));
//            challengeButton.setName("ChallengeButton");
//            playerInfoPanel.add(challengeButton, gbc);
//
//            gbc.gridy = i;
//            gbc.weightx = 1;
//            gbc.weighty = 0;
//
//            friendsEntriesPanel.add(playerInfoPanel, gbc);
//            i++;
//        }
//    }
//
//    /**
//     * Create the panel for each notification.
//     */
//    public void createFriendNotificationPanels() {
//        //TODO removed challenge notifications and add friend notification instead
//        int i = 0;
//
//        for (var notification : client.getFriendRequests()) {
//            JPanel notificationInfoPanel = new JPanel();
//            notificationInfoPanel.setLayout(new GridBagLayout());
//            notificationInfoPanel.setBackground(CustomColor.BLUE_1);
//            notificationInfoPanel.setBorder(BorderFactory.createEmptyBorder(1,0, 1, 0));
//
//            GridBagConstraints gbc = new GridBagConstraints();
//            gbc.fill = GridBagConstraints.BOTH;
//            gbc.weighty = 0;
//
//            gbc.gridx = 0;
//            gbc.gridy = 0;
//            gbc.weightx = 0;
//
//            int buttonSize = (int) (this.getWidth() * 0.04);
//
//            JButton playerAvatar = new JButton();
//            playerAvatar.setPreferredSize(new Dimension(buttonSize, buttonSize));
//            playerAvatar.setIcon(getButtonImage("ProfileButton.png", buttonSize, buttonSize));  // TODO Integration replace ProfileButton.png with getAvatar
//            notificationInfoPanel.add(playerAvatar, gbc);
//
//            gbc.gridx = 1;
//            gbc.weightx = 1;
//
//            JTextField usernameField = new JTextField();
//            usernameField.setText(notification);
//            usernameField.setFocusable(false);
//            usernameField.setBackground(CustomColor.BLUE_2);
//            usernameField.setForeground(CustomColor.GREEN_2);
//            usernameField.setHorizontalAlignment(JTextField.CENTER);
//            usernameField.setBorder(null);
//            usernameField.setFont(new Font("", Font.PLAIN, (int) (this.getWidth() * 0.015)));
//            notificationInfoPanel.add(usernameField, gbc);
//
//            gbc.gridx = 2;
//            gbc.weightx = 0;
//
//            JButton acceptFriendButton = new JButton();
//            acceptFriendButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
//            acceptFriendButton.setIcon(getButtonImage("AcceptButton.png", buttonSize, buttonSize));
//            notificationInfoPanel.add(acceptFriendButton, gbc);
//
//            acceptFriendButton.addActionListener(new ActionListener() {
//                @Override
//                public void actionPerformed(ActionEvent e) {
//                    notificationsChallengeEntriesPanel.remove(notificationInfoPanel);
//                    // TODO Integration add a friend
//                }
//            });
//
//            gbc.gridx = 3;
//            gbc.weightx = 0;
//            JButton declineFriendButton = new JButton();
//            declineFriendButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
//            declineFriendButton.setIcon(getButtonImage("DeclineButton.png", buttonSize, buttonSize));
//            notificationInfoPanel.add(declineFriendButton, gbc);
//
//            gbc.gridy = i;
//            gbc.weightx = 1;
//            gbc.weighty = 0;
//
//            notificationsChallengeEntriesPanel.add(notificationInfoPanel, gbc);
//            i++;
//        }
//    }


    /**
     * Assigns images to components.
     */
    @Override
    protected void assignImages() {
        try {
            addMenuButtonImages();

            searchPlayersButton.setIcon(getButtonImage(searchPlayersButton.getName() + ".png", searchPlayersButton.getWidth(), searchPlayersButton.getHeight()));

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Resize components not already resized by a layout.
     */
    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void updateScene() {
        displayChallengeEntries();
    }

    /**
     * Adds specific listeners to certain swing items
     */
    @Override
    protected void setupListeners() {
        setupMenuButtonListeners();

        /*
        for (Component componentOuter : notificationsChallengeEntriesPanel.getComponents()) {
            JPanel panel = (JPanel) componentOuter;
            String username = "";
            MatchChallenge challenge = null;

            for (Component component : panel.getComponents()) {
                if (component instanceof JTextField) {
                    username = component.getName();
                }
            }

            for (MatchChallenge userChallenge : client.getChallenges()) {
                if (userChallenge.getChallenger().equals(username)) {
                    challenge = userChallenge;
                }
            }


                for (Component componentInner: panel.getComponents()) {
                if (componentInner.getName() != null && componentInner.getName().equals("AcceptChallengeButton")) {
                    JButton button = (JButton) componentInner;
                    MatchChallenge finalChallenge = challenge;
                    button.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            client.acceptChallenge(finalChallenge);
                        }
                    });
                }
            }
        }

         */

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
                new PlayerSearchScene(playerSearchWindow, client);
            }
        });

        friendSearchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (friendSearchField.getText().equals("search")) {
                    friendSearchField.setText("");
                    friendSearchField.setForeground(CustomColor.GREEN_2);
                }
            }
        });

        friendSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Check if the pressed key is the Enter key
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    findFriendSearchResults();
                }
            }
        });

    }

    /*
    private void gameSelectChallengePopup() {
        JDialog challengePopup = new JDialog();
        challengePopup.setBounds((int) (this.getWidth() * 0.25), (int) (this.getHeight() * 0.25), (int) (this.getWidth() * 0.5), (int) (this.getHeight() * 0.5));
        challengePopup.setLayout(new FlowLayout());

        JButton chessButton = new JButton("Chess");
        JButton connect4Button = new JButton("Connect 4");
        JButton ticTacToeButton = new JButton("Tic Tac Toe");


        chessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }

                client.registerChallenge(, String challengedUsername);
            }
        });

        connect4Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();

                    //clientregisterChallenge(Game game, String challengedUsername);
                }
            }
        });

        ticTacToeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();

                    //clientregisterChallenge(Game game, String challengedUsername);
                }
            }
        });

        Dimension buttonSize = new Dimension(100, 100);
        chessButton.setPreferredSize(buttonSize);
        connect4Button.setPreferredSize(buttonSize);
        ticTacToeButton.setPreferredSize(buttonSize);

        challengePopup.add(chessButton);
        challengePopup.add(connect4Button);
        challengePopup.add(ticTacToeButton);

        challengePopup.setVisible(true);

    }

     */

    /**
     * find and display friends according to a players search results.
     */
    private void findFriendSearchResults() {
        String enteredText = friendSearchField.getText();

        friendsEntriesPanel.removeAll();
        friendsEntriesPanel.revalidate();
        friendsEntriesPanel.repaint();

        ArrayList<String> visiblePlayers = new ArrayList<>();

        for (String player : friends) { // TODO replace with friends from
            if (player.toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                visiblePlayers.add(player);
            }
        }

        //createFriendInfoPanels(visiblePlayers); // TODO update search results
    }

    /**
     * Create a new window where a player can search for a player to add as a friend.
     */
    private void setupPlayerSearchWindow() {
        playerSearchWindow = new JFrame();
        playerSearchWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        playerSearchWindow.setBounds((int) (this.getWidth() * 0.25), (int) (this.getHeight() * 0.25), (int) (this.getWidth() * 0.5), (int) (this.getHeight() * 0.5));
        playerSearchWindow.setTitle("Player Search");
        playerSearchWindow.setResizable(false);
        playerSearchWindow.setVisible(true);
        playerSearchWindow.requestFocusInWindow();
    }
}
