package GUI;

import javax.swing.*;
import javax.swing.border.*;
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

    // Color scheme
    private final Color BACKGROUND_COLOR = new Color(32, 34, 37);
    private final Color PANEL_COLOR = new Color(54, 57, 63);
    private final Color ACCENT_COLOR = new Color(114, 137, 218);
    private final Color TEXT_COLOR = new Color(255, 255, 255);
    private final Color SECONDARY_TEXT_COLOR = new Color(185, 187, 190);

    public LeaderboardScene(Window window, String selectedGame) {
        initializeComponents(window, selectedGame);
        setupListeners(window, selectedGame);
        createDummyUsers(20);
        displayUsers(selectedGame);
    }

    private void initializeComponents(Window window, String selectedGame) {
        // Initialize main panel with border layout
        leaderboardPanel = new JPanel(new BorderLayout(20, 20));
        leaderboardPanel.setBackground(BACKGROUND_COLOR);
        leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Create header panel for game title and back button
        JPanel headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setOpaque(false);

        // Set up game name label with modern styling
        gameNameLabel = new JLabel(selectedGame + " Leaderboard");
        gameNameLabel.setFont(new Font("Montserrat", Font.BOLD, 36));
        gameNameLabel.setForeground(TEXT_COLOR);

        // Create back button with icon
        backButton = createStyledButton("← Back", ACCENT_COLOR);

        // Add game name and back button to header
        headerPanel.add(gameNameLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.WEST);

        // Create leaderboard content panel
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setOpaque(false);

        // Create styled scroll pane for user list
        userListPanel = new JPanel();
        userListPanel.setLayout(new BoxLayout(userListPanel, BoxLayout.Y_AXIS));
        userListPanel.setBackground(PANEL_COLOR);

        usersArea = new JScrollPane(userListPanel);
        usersArea.setBorder(BorderFactory.createEmptyBorder());
        usersArea.getViewport().setBackground(PANEL_COLOR);
        usersArea.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        usersArea.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Create attractive header for the leaderboard table
        JPanel tableHeader = createTableHeader();

        // Add table header and user list to content panel
        contentPanel.add(tableHeader, BorderLayout.NORTH);
        contentPanel.add(usersArea, BorderLayout.CENTER);

        // Create footer with start game button
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setOpaque(false);

        startGameButton = createStyledButton("Start Game", new Color(67, 181, 129));
        footerPanel.add(startGameButton);

        // Add all sections to main panel
        leaderboardPanel.add(headerPanel, BorderLayout.NORTH);
        leaderboardPanel.add(contentPanel, BorderLayout.CENTER);
        leaderboardPanel.add(footerPanel, BorderLayout.SOUTH);

        window.add(leaderboardPanel);
        window.setPreferredSize(new Dimension(800, 600));
        window.pack();
        window.setLocationRelativeTo(null);
    }

    private JPanel createTableHeader() {
        JPanel headerPanel = new JPanel(new GridLayout(1, 3));
        headerPanel.setBackground(ACCENT_COLOR);
        headerPanel.setPreferredSize(new Dimension(0, 40));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        JLabel rankLabel = new JLabel("Rank");
        rankLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        rankLabel.setForeground(TEXT_COLOR);

        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        userLabel.setForeground(TEXT_COLOR);

        JLabel scoreLabel = new JLabel("Score");
        scoreLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        scoreLabel.setForeground(TEXT_COLOR);
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        headerPanel.add(rankLabel);
        headerPanel.add(userLabel);
        headerPanel.add(scoreLabel);

        return headerPanel;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Montserrat", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        return button;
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
            users.add(new User("User" + i, (int)(Math.random() * 1000)));
        }

        // Sort users by score (highest first)
        users.sort((u1, u2) -> Integer.compare(u2.getGameScore(null), u1.getGameScore(null)));
    }

    private void displayUsers(String selectedGame) {
        userListPanel.removeAll(); // Clear old data

        int rank = 1;
        for (User user : users) {
            JPanel userPanel = createUserRow(user, rank, selectedGame);
            userListPanel.add(userPanel);
            rank++;
        }

        userListPanel.revalidate();
        userListPanel.repaint();
    }

    private JPanel createUserRow(User user, int rank, String selectedGame) {
        JPanel rowPanel = new JPanel(new GridLayout(1, 3));
        rowPanel.setBackground(rank % 2 == 0 ? PANEL_COLOR : new Color(47, 49, 54));
        rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        rowPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Determine badge for top 3
        String rankText = String.valueOf(rank);
        if (rank == 1) rankText = "🥇 " + rankText;
        else if (rank == 2) rankText = "🥈 " + rankText;
        else if (rank == 3) rankText = "🥉 " + rankText;

        JLabel rankLabel = new JLabel(rankText);
        rankLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        rankLabel.setForeground(SECONDARY_TEXT_COLOR);

        JLabel nameLabel = new JLabel(user.getUsername());
        nameLabel.setFont(new Font("Montserrat", Font.PLAIN, 14));
        nameLabel.setForeground(TEXT_COLOR);

        JLabel scoreLabel = new JLabel(String.valueOf(user.getGameScore(selectedGame)));
        scoreLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        scoreLabel.setForeground(TEXT_COLOR);
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        rowPanel.add(rankLabel);
        rowPanel.add(nameLabel);
        rowPanel.add(scoreLabel);

        return rowPanel;
    }

    // Helper inner class to extend User with random scores
    private static class User {
        private String username;
        private int score;

        public User(String username, int score) {
            this.username = username;
            this.score = score;
        }

        public String getUsername() {
            return username;
        }

        public int getGameScore(String game) {
            return score;
        }
    }
}