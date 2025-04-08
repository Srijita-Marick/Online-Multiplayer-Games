package GUI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class PlayerSearchScene extends Scene {
    private JPanel playersPanel = new JPanel();
    private JScrollPane playersScrollPane = new JScrollPane();
    private JTextField playerSearchField = new JTextField();

    private JFrame playerSearchFrame;

    private static ArrayList<String> players = new ArrayList<>(); // TODO replace with proper integration

    private static int fakePeopleCount = 100;

    public PlayerSearchScene(JFrame frame) {
        playerSearchFrame = frame;
        playerSearchFrame.add(this);

        initializeComponents();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());

        playersPanel.setBackground(CustomColor.BLUE_1);
        playersPanel.setLayout(new GridLayout(0, 1, 0, (int) (this.getWidth() * 0.005)));

        playersScrollPane = new JScrollPane(playersPanel);
        playersScrollPane.setBackground(CustomColor.BLUE_2);
        playersScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        playersScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        playersScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIComponents();

        playerSearchField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.028)));
        playerSearchField.setText("search");
        playerSearchField.setBackground(CustomColor.WHITE_1);
        playerSearchField.setForeground(CustomColor.GRAY);

        createFakePeople();
        createPlayerInfoPanels(players);

        add(playerSearchField, BorderLayout.NORTH);
        add(playersScrollPane, BorderLayout.CENTER);
    }

    public void createPlayerInfoPanels(ArrayList<String> people) {
        for (String player : people) {
            JPanel playerInfoPanel = new JPanel();
            playerInfoPanel.setLayout(new GridBagLayout());

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.BOTH;
            gbc.weighty = 1;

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
            usernameField.setText(player); // TODO: replace with player name
            usernameField.setFocusable(false);
            usernameField.setBackground(CustomColor.BLUE_2);
            usernameField.setForeground(CustomColor.GREEN_2);
            usernameField.setHorizontalAlignment(JTextField.CENTER);
            usernameField.setBorder(null);
            usernameField.setFont(new Font("", Font.PLAIN, (int) (playerSearchFrame.getHeight() * 0.07)));
            playerInfoPanel.add(usernameField, gbc);

            gbc.gridx = 2;
            gbc.weightx = 0;

            JButton friendButton = new JButton();
            friendButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            friendButton.setIcon(getButtonImage("ProfileSearchPlayerButton.png", buttonSize, buttonSize));
            playerInfoPanel.add(friendButton, gbc);

            gbc.gridx = 3;
            gbc.weightx = 0;

            JButton challengeButton = new JButton();
            challengeButton.setPreferredSize(new Dimension(buttonSize, buttonSize));
            challengeButton.setIcon(getButtonImage("ChallengePlayerButton.png", buttonSize, buttonSize));
            playerInfoPanel.add(challengeButton, gbc);

            playersPanel.add(playerInfoPanel);
        }
    }

    public static void createFakePeople() {
        for (int i = 0; i < fakePeopleCount; i++) {
            players.add("username " + i);
        }
    }

    @Override
    protected void assignImages() {
    }

    @Override
    protected void resizeComponents() {
    }

    @Override
    protected void setupListeners() {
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
                    findGameSearchResults();
                }
            }
        });
    }

    private void findGameSearchResults() {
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

    private void editUIComponents() {
        playersScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        playersScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        playersScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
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