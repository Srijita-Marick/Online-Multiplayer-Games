package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;

import static javax.swing.UIManager.getInsets;

public class ProfilePlayerSearchScene {
    private JPanel playerSearchPanel;
    private JPanel playersPanel;
    private JScrollPane playersScrollPane;
    private JTextField playerSearchArea;

    private int playerCount = 100;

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


    private void initializePlayerInfoPanel(JFrame playerSearchWindow, int friendNum, String username) {
        JPanel friendInfoPanel = new JPanel();
        friendInfoPanel.setLayout(null);
        friendInfoPanel.setBounds(0, (int) (playersScrollPane.getHeight() * 0.13) * friendNum, playersScrollPane.getWidth(), (int) (playersScrollPane.getHeight() * 0.125));
        friendInfoPanel.setBackground(CustomColor.GREEN_2);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/FriendProfileImage.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (playersScrollPane.getHeight() * 0.125), (int) (playersScrollPane.getHeight() * 0.125), Image.SCALE_SMOOTH));

        JButton friendPFP = new JButton(resizedImage);
        friendPFP.setBounds(0, 0, (int) (playersScrollPane.getHeight() * 0.125), (int) (playersScrollPane.getHeight() * 0.125));
        friendPFP.setBorder(null);
        friendPFP.setFocusable(false);

        JTextField friendUsername = new JTextField();
        friendUsername.setBounds((int) (playersScrollPane.getHeight() * 0.13), 0, (int) (playersScrollPane.getWidth() * 0.70), (int) (playersScrollPane.getHeight() * 0.125));
        friendUsername.setBackground(CustomColor.GREEN_2);
        friendUsername.setForeground(Color.BLACK);
        friendUsername.setBorder(null);
        friendUsername.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (friendUsername.getHeight() * 0.50))); // TODO choose and set the font
        friendUsername.setText(username);
        friendUsername.setHorizontalAlignment(SwingConstants.CENTER);
        friendUsername.setFocusable(false);

        JButton challengeFriend = new JButton();
        challengeFriend.setBackground(CustomColor.GREEN);
        challengeFriend.setBounds((int) ((int) (playersScrollPane.getHeight() * 0.120 * 2) + (playersScrollPane.getWidth() * 0.625)), 0, (int) (playersScrollPane.getHeight() * 0.125), (int) (playersScrollPane.getHeight() * 0.125));
        challengeFriend.setFocusable(false);

        JButton removeFriend = new JButton();
        removeFriend.setBackground(CustomColor.RED);
        removeFriend.setBounds((int) ((int) (playersScrollPane.getHeight() * 0.120 * 3) + (playersScrollPane.getWidth() * 0.625)), 0, (int) (playersScrollPane.getHeight() * 0.125), (int) (playersScrollPane.getHeight() * 0.125));
        removeFriend.setFocusable(false);

        friendInfoPanel.add(friendPFP);
        friendInfoPanel.add(friendUsername);
        friendInfoPanel.add(challengeFriend);
        friendInfoPanel.add(removeFriend);

        playersPanel.add(friendInfoPanel);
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
