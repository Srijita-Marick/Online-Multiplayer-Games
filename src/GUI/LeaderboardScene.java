package GUI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class LeaderboardScene extends Scene {

    private JPanel leaderboardPanel;
    private JButton startGameButton;
    private JButton backButton;
    private JScrollPane usersArea;
    private JLabel gameNameLabel;
    private JPanel userListPanel;
    private ArrayList<User> users = new ArrayList<>();

    public LeaderboardScene(Window window, String selectedGame) {
        initializeComponents(window, selectedGame);
        setupListeners(window, selectedGame);
        createDummyUsers(20);
        displayUsers(selectedGame);
    }

    private void initializeComponents(Window window, String selectedGame) {
        leaderboardPanel = new JPanel();
        startGameButton = new JButton("Start " + selectedGame);
        backButton = new JButton("Back");
        usersArea = new JScrollPane();
        gameNameLabel = new JLabel(selectedGame);

        // Customize game name label appearance
        gameNameLabel.setFont(new Font("Serif", Font.ITALIC, 40));

        userListPanel = new JPanel();
        userListPanel.setLayout(new BoxLayout(userListPanel, BoxLayout.Y_AXIS));
        usersArea.setViewportView(userListPanel); // Attach to scroll pane

        window.add(leaderboardPanel);
        leaderboardPanel.add(gameNameLabel);
        leaderboardPanel.add(startGameButton);
        leaderboardPanel.add(backButton);
        leaderboardPanel.add(usersArea);
    }

    private void setupListeners(Window window, String selectedGame) {
        backButton.addActionListener(e -> {
            leaderboardPanel.setVisible(false);
            new GameLibraryScene(window);
        });

        startGameButton.addActionListener(e -> {
            leaderboardPanel.setVisible(false);
            switch (selectedGame) {
                case "Chess" -> new ChessScene(window);
                case "Tic Tac Toe" -> new TicTacToeScene(window);
                case "Connect 4" -> new ConnectFourScene(window);
            }
        });
    }

    private void createDummyUsers(int numUsers) {
        for (int i = 1; i <= numUsers; i++) {
            users.add(new User("User" + i));
        }
    }

    private void displayUsers(String selectedGame) {
        userListPanel.removeAll(); // Clear old data
        for (User user : users) {
            JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            userPanel.add(new JLabel(user.getUsername() + " - Score: " + user.getGameScore(selectedGame)));
            userListPanel.add(userPanel);
        }
        userListPanel.revalidate();
        userListPanel.repaint();
    }

    // Optional: Custom component creation can be placed here if needed
    private void createUIComponents() {
        // Custom component initialization
    }
}
