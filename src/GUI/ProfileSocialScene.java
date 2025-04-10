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

    private JPanel challengeNotificationsPanel = new JPanel();
    private JPanel challengeNotificationsEntriesPanel = new JPanel();
    private JScrollPane challengeNotificationsScrollPane = new JScrollPane();
    private JTextField challengeNotificationsField = new JTextField();

    private JPanel friendsRequestsNotificationsPanel = new JPanel();
    private JPanel friendsRequestsNotificationsEntriesPanel = new JPanel();
    private JScrollPane friendsRequestsNotificationsScrollPane = new JScrollPane();
    private JTextField friendsRequestsNotificationsField = new JTextField();


    private JPanel innerNotificationsPanel = new JPanel();
    private JPanel scrollBoxsPanel = new JPanel();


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


        challengeNotificationsField.setText("Challenge Notifications");
        challengeNotificationsField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        challengeNotificationsField.setFocusable(false);
        challengeNotificationsField.setBorder(null);
        challengeNotificationsField.setForeground(CustomColor.GREEN_2);
        challengeNotificationsField.setBackground(CustomColor.BLUE_2);

        challengeNotificationsEntriesPanel.setBackground(CustomColor.BLUE_1);
        challengeNotificationsEntriesPanel.setLayout(new GridBagLayout());

        challengeNotificationsScrollPane = new JScrollPane(challengeNotificationsEntriesPanel);
        challengeNotificationsScrollPane.setBackground(CustomColor.BLUE_2);
        challengeNotificationsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        challengeNotificationsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        challengeNotificationsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIScrollPane(challengeNotificationsScrollPane);

        challengeNotificationsPanel.setLayout(new BorderLayout());
        challengeNotificationsPanel.setBackground(CustomColor.BLUE_2);
        challengeNotificationsPanel.add(challengeNotificationsField, BorderLayout.NORTH);
        challengeNotificationsPanel.add(challengeNotificationsScrollPane, BorderLayout.CENTER);


        friendsRequestsNotificationsField.setText("Friend Notifications");
        friendsRequestsNotificationsField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        friendsRequestsNotificationsField.setFocusable(false);
        friendsRequestsNotificationsField.setBorder(null);
        friendsRequestsNotificationsField.setForeground(CustomColor.GREEN_2);
        friendsRequestsNotificationsField.setBackground(CustomColor.BLUE_2);

        friendsRequestsNotificationsEntriesPanel.setBackground(CustomColor.BLUE_1);
        friendsRequestsNotificationsEntriesPanel.setLayout(new GridBagLayout());

        friendsRequestsNotificationsScrollPane = new JScrollPane(friendsRequestsNotificationsEntriesPanel);
        friendsRequestsNotificationsScrollPane.setBackground(CustomColor.BLUE_2);
        friendsRequestsNotificationsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        friendsRequestsNotificationsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        friendsRequestsNotificationsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIScrollPane(friendsRequestsNotificationsScrollPane);

        friendsRequestsNotificationsPanel.setLayout(new BorderLayout());
        friendsRequestsNotificationsPanel.setBackground(CustomColor.BLUE_2);
        friendsRequestsNotificationsPanel.add(friendsRequestsNotificationsField, BorderLayout.NORTH);
        friendsRequestsNotificationsPanel.add(friendsRequestsNotificationsScrollPane, BorderLayout.CENTER);

        notificationsPanel.setLayout(new GridLayout(2, 1));
        notificationsPanel.setBackground(CustomColor.BLUE_2);
        notificationsPanel.add(challengeNotificationsPanel);
        notificationsPanel.add(friendsRequestsNotificationsPanel);

        innerFriendsPanel.setLayout(new BorderLayout());
        innerFriendsPanel.add(friendsField, BorderLayout.NORTH);
        innerFriendsPanel.add(friendsPanel, BorderLayout.CENTER);

        scrollBoxsPanel.setLayout(new GridLayout(0, 2, 0, (int) (this.getWidth() * 0.005)));
        scrollBoxsPanel.add(innerFriendsPanel);
        scrollBoxsPanel.add(notificationsPanel);

        displayChallengeEntries();
        displayFriendRequestEntries();

        add(topPanel, BorderLayout.NORTH);
        add(scrollBoxsPanel, BorderLayout.CENTER);
    }

    public void displayChallengeEntries() {
        int i = 0;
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

            challengeNotificationsEntriesPanel.add(playerInfoPanel, gbc);
            i++;
        }

    }


    private void displayFriendRequestEntries() {
        int i = 0;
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

            JButton declineFriendRequestButton = new JButton();
            declineFriendRequestButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            declineFriendRequestButton.setIcon(getButtonImage("DeclineButton.png", buttonSize, buttonSize));
            declineFriendRequestButton.setName("DeclineFriendRequestButton");
            playerInfoPanel.add(declineFriendRequestButton, gbc);

            declineFriendRequestButton.addActionListener(new ActionListener() {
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

            JButton acceptFriendRequestButton = new JButton();
            acceptFriendRequestButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            acceptFriendRequestButton.setIcon(getButtonImage("AcceptButton.png", buttonSize, buttonSize));
            acceptFriendRequestButton.setName("AcceptFriendRequestButton");
            playerInfoPanel.add(acceptFriendRequestButton, gbc);
            acceptFriendRequestButton.addActionListener(new ActionListener() {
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

            friendsRequestsNotificationsEntriesPanel.add(playerInfoPanel, gbc);
            i++;
        }

    }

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
        for (Component componentOuter : challengeNotificationsEntriesPanel.getComponents()) {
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
