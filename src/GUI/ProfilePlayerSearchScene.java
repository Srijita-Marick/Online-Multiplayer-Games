package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

public class ProfilePlayerSearchScene {
    private JPanel playerSearchPanel;
    private JPanel playersPanel;
    private JScrollPane playersScrollPane;
    private JTextField playerSearchArea;

    private int playerCount = 100; // Temp

    public ProfilePlayerSearchScene(JFrame playerSearchWindow) {
        initializeComponents(playerSearchWindow);
        setupListeners(playerSearchWindow);

    }

    private void initializeComponents(JFrame playerSearchWindow) {
        playerSearchPanel = new JPanel();
        playerSearchPanel.setBounds(0, 0, playerSearchWindow.getWidth(), playerSearchWindow.getHeight());
        playerSearchPanel.setBackground(CustomColor.BLUE_2);
        playerSearchPanel.setLayout(null);

        int playersPanelHeight = (int) ((((int) (playerSearchWindow.getHeight() * 0.75) - playerSearchWindow.getInsets().top)) * (0.005 + (0.13 * playerCount))); // :(
        playersPanel = new JPanel();
        playersPanel.setBackground(CustomColor.BLUE_1);
        playersPanel.setLayout(null);
        playersPanel.setPreferredSize(new Dimension(0, playersPanelHeight));

        // Allows the JPanel to scroll
        playersScrollPane = new JScrollPane(playersPanel);
        playersScrollPane.setBorder(null);
        playersScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        playersScrollPane.setBounds((int) (playerSearchWindow.getWidth() * 0.02), (int) (playerSearchWindow.getHeight() * 0.25), (int) (playerSearchWindow.getWidth() * 0.96), (int) (playerSearchWindow.getHeight() * 0.75) - playerSearchWindow.getInsets().top); // insets refers to title bar
        playersScrollPane = editUIComponents(playersScrollPane); // Changes scroll bar to have a custom look

        playerSearchArea = new JTextField();
        playerSearchArea.setBounds((int) (playerSearchWindow.getWidth() * 0.20), (int) (playerSearchWindow.getHeight() * 0.10), (int) (playerSearchWindow.getWidth() * 0.60), (int) (playerSearchWindow.getHeight() * 0.10));
        playerSearchArea.setBackground(CustomColor.WHITE_1);
        playerSearchArea.setFont(new Font("", Font.PLAIN, (int) (playerSearchArea.getHeight() * 0.80))); // TODO choose and set the font
        playerSearchArea.setForeground(CustomColor.GRAY);
        playerSearchArea.setText("search");

        playerSearchPanel.add(playersScrollPane);
        playerSearchPanel.add(playerSearchArea);

        displayPlayers(playerSearchWindow); // TODO don't display anyone unless the player asks to.

        playerSearchWindow.add(playerSearchPanel);
    }

    private void displayPlayers(JFrame playerSearchWindow) {
        for (int i = 0; i < playerCount; i++) {
            initializePlayerInfoPanel(playerSearchWindow, i, "friend username " + i);
        }

    }

    private void setupListeners(JFrame userSearchWindow) {
    }


    private void initializePlayerInfoPanel(JFrame playerSearchWindow, int playerCount, String username) {
        JPanel playerInfoPanel = new JPanel();
        playerInfoPanel.setLayout(null);
        playerInfoPanel.setBounds(0, (int) (playersScrollPane.getHeight() * 0.13) * playerCount, playersScrollPane.getWidth(), (int) (playersScrollPane.getHeight() * 0.125));
        playerInfoPanel.setBackground(CustomColor.GREEN_2);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/FriendProfileImage.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (playersScrollPane.getHeight() * 0.125), (int) (playersScrollPane.getHeight() * 0.125), Image.SCALE_SMOOTH));

        JButton playerPFP = new JButton(resizedImage);
        playerPFP.setBounds(0, 0, (int) (playersScrollPane.getHeight() * 0.125), (int) (playersScrollPane.getHeight() * 0.125));
        playerPFP.setBorder(null);
        playerPFP.setFocusable(false);

        JTextField usernameTextField = new JTextField();
        usernameTextField.setBounds(playerPFP.getWidth(), 0, playersScrollPane.getWidth() - playerPFP.getWidth() * 3 - (int) (playersScrollPane.getWidth() * 0.02), playerPFP.getHeight());
        usernameTextField.setBackground(CustomColor.ORANGE);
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

        playersPanel.add(playerInfoPanel);
    }


    private JScrollPane editUIComponents(JScrollPane scrollPane) {
        // TODO make it so it passes in a pane and then returns it rather than individually editing each pane
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (scrollPane.getWidth() * 0.02);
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
