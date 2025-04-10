package GUI;

import match_making.Game;
import networking.Client;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * Displays UI components for selecting finding a player.
 */
public class PlayerSearchScene extends Scene {
    private JPanel playersPanel = new JPanel();
    private JScrollPane playersScrollPane = new JScrollPane();
    private JTextField playerSearchField = new JTextField();

    private JFrame playerSearchFrame;

    private static ArrayList<String> players = new ArrayList<>(); // TODO replace with proper integration

    private static int fakePeopleCount = 7;

    public PlayerSearchScene(JFrame frame, Client client) {
        super(client);
        playerSearchFrame = frame;
        playerSearchFrame.add(this);

        initializeComponents();
        setupListeners();
    }

    /**
     * Initializes the base information of components.
     */
    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());

        playersPanel.setBackground(CustomColor.BLUE_1);
        playersPanel.setLayout(new GridBagLayout());

        playersScrollPane = new JScrollPane(playersPanel);
        playersScrollPane.setBackground(CustomColor.BLUE_2);
        playersScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        playersScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        playersScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIScrollPane(playersScrollPane);

        playerSearchField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.028)));
        playerSearchField.setText("search");
        playerSearchField.setBackground(CustomColor.WHITE_1);
        playerSearchField.setForeground(CustomColor.GRAY);

        retrievePlayers();
        createPlayerInfoPanels(players);

        add(playerSearchField, BorderLayout.NORTH);
        add(playersScrollPane, BorderLayout.CENTER);
    }

    /**
     * Creates a panel for each player.
     * @param people list of players to create an info panel for.
     */
    public void createPlayerInfoPanels(ArrayList<String> people) { // TODO get from client
        int i = 0;

        for (String username : client.getOnlinePLayers()) {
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

            int buttonSize = (int) (playerSearchFrame.getWidth() * 0.10);

            JButton playerAvatar = new JButton();
            playerAvatar.setPreferredSize(new Dimension(buttonSize, buttonSize));
            playerAvatar.setIcon(getButtonImage("ProfileButton.png", buttonSize, buttonSize));
            playerInfoPanel.add(playerAvatar, gbc);

            gbc.gridx = 1;
            gbc.weightx = 1;

            JTextField usernameField = new JTextField();
            usernameField.setText(username);
            usernameField.setName(username);
            usernameField.setFocusable(false);
            usernameField.setBackground(CustomColor.BLUE_2);
            usernameField.setForeground(CustomColor.GREEN_2);
            usernameField.setHorizontalAlignment(JTextField.CENTER);
            usernameField.setBorder(null);
            usernameField.setFont(new Font("", Font.PLAIN, (int) (playerSearchFrame.getHeight() * 0.07)));
            playerInfoPanel.add(usernameField, gbc);

            gbc.gridx = 2;
            gbc.weightx = 0;

            JButton sendFriendRequestButton = new JButton();
            sendFriendRequestButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            sendFriendRequestButton.setIcon(getButtonImage("ProfileSearchPlayerButton.png", buttonSize, buttonSize));
            sendFriendRequestButton.setName("FriendRequestButton");
            playerInfoPanel.add(sendFriendRequestButton, gbc);

            sendFriendRequestButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    client.sendFriendRequest(usernameField.getName()); // TODO: need to make usernameField.getName() works above.
                }
            });

            gbc.gridx = 3;
            gbc.weightx = 0;

            JButton sendChallengeRequestButton = new JButton();
            sendChallengeRequestButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            sendChallengeRequestButton.setIcon(getButtonImage("ChallengePlayerButton.png", buttonSize, buttonSize));
            sendChallengeRequestButton.setName("ChallengeButton");
            playerInfoPanel.add(sendChallengeRequestButton, gbc);

            sendChallengeRequestButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // TODO make a popup window appear with a selection of each game. this will only work for one game right now.
                    //client.registerChallenge(missing game stuff, usernameField.getName()); // TODO make it so usernameField.getName() works above
                }
            });

            gbc.gridy = i;
            gbc.weightx = 1;
            gbc.weighty = 0;

            playersPanel.add(playerInfoPanel, gbc);
            i++;
        }
    }

    /**
     * Creates fake people for the purpose of testing.
     */
    public static void retrievePlayers() {
        for (int i = 0; i < fakePeopleCount; i++) {
            players.add("username " + i);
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

    }

    /**
     * Adds specific listeners to components.
     */
    @Override
    protected void setupListeners() {
        for (Component componentOuter : playersPanel.getComponents()) {
            JPanel panel = (JPanel) componentOuter;

            for (Component componentInner: panel.getComponents()) {
                if (componentInner.getName() != null && componentInner.getName().equals("ChallengeButton")) {
                    JButton button = (JButton) componentInner;


                    button.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            gameSelectChallengePopup(panel);
                        }
                    });
                }
            }
        }

        playerSearchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (playerSearchField.getText().equals("search")) {
                    playerSearchField.setText("");
                    playerSearchField.setForeground(CustomColor.GREEN_2);
                }
            }
        });

        playerSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                // Check if the pressed key is the Enter key
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    findPlayerSearchResults();
                }
            }
        });
    }

    private void gameSelectChallengePopup(JPanel panel) {
        String username = null;

        for (Component component : panel.getComponents()) {
            if (component instanceof JTextField) {
                username = component.getName();
            }
        }

        JDialog challengePopup = new JDialog();
        challengePopup.setBounds((int) (this.getWidth() * 0.25), (int) (this.getHeight() * 0.25), (int) (this.getWidth() * 0.5), (int) (this.getHeight() * 0.5));
        challengePopup.setLayout(new FlowLayout());

        JButton chessButton = new JButton("Chess");
        JButton connect4Button = new JButton("Connect 4");
        JButton ticTacToeButton = new JButton("Tic Tac Toe");

        String finalUsername = username;
        chessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                client.registerChallenge(Game.Chess, finalUsername);
            }
        });

        connect4Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                client.registerChallenge(Game.ConnectFour, finalUsername);
            }
        });

        ticTacToeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                client.registerChallenge(Game.TicTacToe, finalUsername);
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

    @Override
    protected void assignImages() {

    }

    /**
     * Displays the search results for a specific player.
     */
    private void findPlayerSearchResults() {
        String enteredText = playerSearchField.getText();

        playersPanel.removeAll();
        playersPanel.revalidate();
        playersPanel.repaint();

        ArrayList<String> visiblePlayers = new ArrayList<>();

        for (String player : players) {
            if (player.toLowerCase().contains(enteredText.toLowerCase().replace(" ", ""))) {
                visiblePlayers.add(player);
            }
        }

        createPlayerInfoPanels(visiblePlayers);
    }
}