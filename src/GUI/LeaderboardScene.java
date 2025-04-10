package GUI;

import GUI.Games.Chess;
import GUI.Games.ConnectFour;
import GUI.Games.GameScene;
import GUI.Games.TicTacToe;
import leaderboard.GameStatistics;
import leaderboard.Leaderboard;
import match_making.Game;
import networking.Client;
import networking.server_events.MatchFoundEvent;
import networking.server_events.ServerEventListener;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class LeaderboardScene extends Scene {

    private JPanel leaderboardPanel;
    private JButton startGameButton;
    private JButton backButton;
    private JScrollPane usersArea;
    private JLabel gameNameLabel;
    private JPanel userListPanel;

    // Using the pixel art theme color palette from the image
    private final Color BACKGROUND_COLOR = new Color(43, 83, 71);      // Darker teal background
    private final Color PANEL_COLOR = new Color(53, 93, 81);           // Medium teal panel
    private final Color ACCENT_COLOR = new Color(140, 171, 115);       // Light green accent
    private final Color SECONDARY_ACCENT = new Color(207, 219, 157);   // Pale yellow accent
    private final Color TEXT_COLOR = new Color(230, 237, 208);         // Off-white text
    private final Color SECONDARY_TEXT_COLOR = new Color(190, 210, 182); // Slightly darker text
    private final Color HIGHLIGHT_COLOR = new Color(88, 129, 105);     // Highlight green
    private final Color BUTTON_COLOR = new Color(90, 134, 127);        // Teal button
    private final Color POSITIVE_BUTTON_COLOR = new Color(126, 174, 118); // Green button

    // Rank colors
    private final Color GOLD_COLOR = new Color(217, 201, 127);         // Gold for 1st place
    private final Color SILVER_COLOR = new Color(186, 200, 183);       // Silver for 2nd place
    private final Color BRONZE_COLOR = new Color(169, 151, 95);        // Bronze for 3rd place

    // Font
    private final Font FONT = new Font("Monospaced", Font.PLAIN, 16);

    private Timer timer;
    private boolean isQueued = false;
    private Leaderboard leaderboard;

    private String selectedGame;
    // User
    private class User{
        public String username;
        public int elo;
        public float winRate;

        public User(String username, int elo, float winRate) {
            this.username = username;
            this.elo = elo;
            this.winRate = winRate;
        }

    }

    private ArrayList<User> users = new ArrayList<>();

    private boolean isFriendsSorted = false;


    public LeaderboardScene(Client client, String selectedGame) {
        super(client);
        this.selectedGame = selectedGame;
        leaderboard = client.requestLeaderboard(Game.valueOf(selectedGame));
        getUsers(leaderboard.getData());
        initializeComponents();
        setupListeners();
        displayUsers();
    }

    @Override
    protected void initializeComponents() {
        setupMainPanel();
        JPanel headerPanel = createHeaderPanel();
        JPanel containerPanel = createContentContainerPanel();
        JPanel footerPanel = createFooterPanel();

        // Add all sections to main panel
        leaderboardPanel.add(headerPanel, BorderLayout.NORTH);
        leaderboardPanel.add(containerPanel, BorderLayout.CENTER);
        leaderboardPanel.add(footerPanel, BorderLayout.SOUTH);

        this.add(leaderboardPanel);
        this.setPreferredSize(new Dimension(800, 600));
    }


    private void setupMainPanel() {
        // Initialize main panel with border layout
        leaderboardPanel = new JPanel(new BorderLayout(20, 20));
        leaderboardPanel.setBackground(BACKGROUND_COLOR);
        leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
    }

    private JPanel createHeaderPanel() {
        // Create header panel for game title and back button
        JPanel headerPanel = new JPanel(new BorderLayout(15, 0));
        headerPanel.setOpaque(false);

        // Set up game name label with pixel art styling
        JLabel gameNameLabel = new JLabel(selectedGame + " Leaderboard");
        gameNameLabel.setFont(new Font("Monospaced", Font.BOLD, 36));
        gameNameLabel.setForeground(SECONDARY_ACCENT);

        // Create pixel art styled back button
        JButton backButton = createPixelStyledButton("← Back", BUTTON_COLOR);
        backButton.addActionListener(e -> {
            showScene(App.GAME_LIBRARY);
        });

        // Add game name and back button to header
        headerPanel.add(gameNameLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.WEST);

        return headerPanel;
    }

    private JPanel createContentContainerPanel() {
        // Create a container panel with pixel art styling
        JPanel containerPanel = new JPanel(new BorderLayout(0, 15));
        containerPanel.setBackground(PANEL_COLOR);
        containerPanel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 10, 10, 10),
                new CompoundBorder(
                        new LineBorder(ACCENT_COLOR, 2, false),
                        new LineBorder(PANEL_COLOR, 3, false)
                )
        ));

        // Create leaderboard content panel
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setOpaque(false);

        // Create user list panel
        userListPanel = createUserListPanel();

        // Create styled scroll pane for user list
        JScrollPane usersArea = createScrollPane(userListPanel);

        // Create attractive header for the leaderboard table
        JPanel tableHeader = createTableHeader();

        // Add table header and user list to content panel
        contentPanel.add(tableHeader, BorderLayout.NORTH);
        contentPanel.add(usersArea, BorderLayout.CENTER);

        // Add content panel to container panel
        containerPanel.add(contentPanel, BorderLayout.CENTER);

        return containerPanel;
    }

    private JPanel createUserListPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(PANEL_COLOR);
        return panel;
    }

    private JScrollPane createScrollPane(JPanel contentPanel) {
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(PANEL_COLOR);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Apply custom scrollbar styling
        customizeScrollBar(scrollPane);

        return scrollPane;
    }

    private void customizeScrollBar(JScrollPane scrollPane) {
        JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
        verticalScrollBar.setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = SECONDARY_ACCENT;
                this.trackColor = PANEL_COLOR;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) {
                    return;
                }

                Graphics2D g2 = (Graphics2D) g.create();

                // Draw pixelated-looking thumb
                g2.setColor(thumbColor);
                g2.fillRect(thumbBounds.x + 2, thumbBounds.y + 2,
                        thumbBounds.width - 4, thumbBounds.height - 4);

                // Draw pixel-like border
                g2.setColor(ACCENT_COLOR);
                g2.drawRect(thumbBounds.x + 1, thumbBounds.y + 1,
                        thumbBounds.width - 3, thumbBounds.height - 3);

                g2.dispose();
            }
        });
    }

    private JPanel createFooterPanel() {
        // space the footer from left to right
        JPanel footerPanel = new JPanel(new GridLayout(1, 2));
        footerPanel.setBackground(PANEL_COLOR);

        // sort if friend
        JButton sortButton = createPixelStyledButton("Sort by Friends", POSITIVE_BUTTON_COLOR);
        sortButton.setFont(FONT);
        sortButton.setHorizontalAlignment(SwingConstants.LEFT);
        sortButton.addActionListener(e -> {
            if (!isFriendsSorted) {
                getUsers(leaderboard.getFilteredByFriends().getData());
            }
            else{
                getUsers(leaderboard.getData());
            }
            isFriendsSorted = !isFriendsSorted;
            displayUsers();
        });

        footerPanel.add(sortButton);

        JButton joinQueueButton = createPixelStyledButton("Join Queue", POSITIVE_BUTTON_COLOR);
        joinQueueButton.setFont(FONT);
        joinQueueButton.addActionListener(e -> {
            if (isQueued) return;
            timer = new Timer();
            TimerTask task = new MatchQueryTask(client, Game.valueOf(selectedGame));
            timer.schedule(task, 0, 5000);
//            showScene(App.LOADING);
//            boolean foundGame = false;
//            while (!foundGame) {
//                foundGame = (client.findGame(Enum.valueOf(Game.class, selectedGame)));
//                if (!foundGame) {
//                    if (
//                            JOptionPane.showConfirmDialog(
//                                    this,
//                                    "Unable to find a game. Would you like to retry?",
//                                    "OMG! (Online Multiplayer (Board) Games!)",
//                                    JOptionPane.YES_NO_OPTION)
//                                    != JOptionPane.YES_OPTION
//                    ) {
//                        break;
//                    }
//                }
//            }
//            if (foundGame) {
//                ListOfGames.getGame(getApp(), selectedGame, client);
//                showScene(selectedGame);
//            } else {
//                launchLeaderboard(selectedGame);
//            }
        });

        footerPanel.add(joinQueueButton);

        JButton leaveQueueButton = createPixelStyledButton("Leave Queue", POSITIVE_BUTTON_COLOR);
        leaveQueueButton.setFont(FONT);
        leaveQueueButton.addActionListener(e -> {
            timer.cancel();
            timer.purge();
            client.leaveQueue(Game.valueOf(selectedGame));
        });

        footerPanel.add(leaveQueueButton);

        return footerPanel;
    }

    private JPanel createTableHeader() {
        JPanel headerPanel = new JPanel(new GridLayout(1, 3));
        headerPanel.setBackground(HIGHLIGHT_COLOR);
        headerPanel.setPreferredSize(new Dimension(0, 40));
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(ACCENT_COLOR, 1, false),
                BorderFactory.createEmptyBorder(0, 10, 0, 10)
        ));

        JLabel rankLabel = new JLabel("Rank");
        rankLabel.setFont(FONT);
        rankLabel.setForeground(TEXT_COLOR);

        JButton userLabel = createSimpleButton("Username");
        userLabel.setFont(FONT);
        userLabel.setForeground(TEXT_COLOR);
        userLabel.setHorizontalAlignment(SwingConstants.LEFT);

        JButton eloLabel = createSimpleButton("ELO");
        eloLabel.setFont(FONT);
        eloLabel.setForeground(TEXT_COLOR);
        eloLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JButton winRateLabel = createSimpleButton("Win Rate");
        winRateLabel.setFont(FONT);
        winRateLabel.setForeground(TEXT_COLOR);
        winRateLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        // Add action listeners for sorting buttons
        winRateLabel.addActionListener(e -> {
            // Sort users by wins
            ArrayList<User> sortedUsers = users;
            sortedUsers.sort((u1, u2) -> Float.compare(u2.winRate, u1.winRate));
            displayUsers();
        });

        eloLabel.addActionListener(e -> {
            // Sort users by ELO
            ArrayList<User> sortedUsers = users;
            sortedUsers.sort((u1, u2) -> Integer.compare(u2.elo, u1.elo));
            displayUsers();
        });

        userLabel.addActionListener(e -> {
            // Sort users by name
            ArrayList<User> sortedUsers = users;
            sortedUsers.sort((u1, u2) -> u1.username.compareTo(u2.username));
            displayUsers();
        });


        headerPanel.add(rankLabel);
        headerPanel.add(userLabel);
        headerPanel.add(eloLabel);
        headerPanel.add(winRateLabel);

        return headerPanel;
    }

    private static JButton createSimpleButton(String text) {
        JButton button = new JButton(text);
        button.setForeground(Color.BLACK);
        button.setBackground(Color.WHITE);
        button.setBorder(null);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JButton createPixelStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(FONT);
        button.setBackground(bgColor);
        button.setForeground(TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(bgColor.darker(), 2, false),
                BorderFactory.createEmptyBorder(8, 18, 8, 18)
        ));
        button.setContentAreaFilled(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Add pixel art hover effect
        addButtonHoverEffect(button, bgColor);

        return button;
    }

    private void addButtonHoverEffect(JButton button, Color baseColor) {
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.brighter());
                button.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(SECONDARY_ACCENT, 2, false),
                        BorderFactory.createEmptyBorder(8, 18, 8, 18)
                ));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(baseColor.darker(), 2, false),
                        BorderFactory.createEmptyBorder(8, 18, 8, 18)
                ));
            }

            public void mousePressed(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.darker());
            }

            public void mouseReleased(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });
    }

    @Override
    protected void setupListeners() {

//        startGameButton.addActionListener(e -> {
//            showScene(App.LOADING);
//            boolean foundGame = false;
//            while (!foundGame) {
//                foundGame = (client.findGame(Enum.valueOf(Game.class, selectedGame)));
//                if (!foundGame) {
//                    if (
//                            JOptionPane.showConfirmDialog(
//                            this,
//                            "Unable to find a game. Would you like to retry?",
//                            "OMG! (Online Multiplayer (Board) Games!)",
//                            JOptionPane.YES_NO_OPTION)
//                            != JOptionPane.YES_OPTION
//                    ) {
//                        break;
//                    }
//                }
//            }
//            if (foundGame) {
//                ListOfGames.getGame(getApp(), selectedGame, client);
//                showScene(selectedGame);
//            } else {
//                launchLeaderboard(selectedGame);
//            }
//        });

        client.addServerEventListener(new ServerEventListener() {
            @Override
            public void matchFound(MatchFoundEvent e) {
                timer.cancel();
                timer.purge();
                var scene = ListOfGames.getGame(getApp(), selectedGame, client);
                scene.updateBoard(e.getGameState().board());
                showScene(selectedGame);
            }
        });
    }

    private ArrayList<User> getUsers(ArrayList<GameStatistics> stats) {
        users.clear();
        for (GameStatistics s : stats) {
            users.add(new User(s.getUsername(), s.getELO(), s.getWinRate()));
        }

        // Sort users by score (highest first)
        users.sort((u1, u2) -> Integer.compare(u2.elo, u1.elo));
        return users;
    }

    private void displayUsers() {
        userListPanel.removeAll(); // Clear old data

        int rank = 1;
        for (User user : users) {
            JPanel userPanel = createUserRow(user, rank);
            userListPanel.add(userPanel);
            rank++;
        }

        userListPanel.revalidate();
        userListPanel.repaint();
    }


    private JPanel createUserRow(User user, int rank) {
        JPanel rowPanel = new JPanel(new GridLayout(1, 3));

        // Apply styling based on rank
        styleUserRow(rowPanel, rank);

        // Rank label with pixel art styled badge for top 3
        JLabel rankLabel = createRankLabel(rank);

        // Username label with pixel art styling
        JLabel nameLabel = new JLabel(user.username);
        nameLabel.setFont(FONT);
        nameLabel.setForeground(rank <= 3 ? SECONDARY_ACCENT : TEXT_COLOR);

        // Score label
        JLabel eloLabel = new JLabel(String.valueOf(user.elo));
        eloLabel.setFont(FONT);
        eloLabel.setForeground(rank <= 3 ? SECONDARY_ACCENT : TEXT_COLOR);
        eloLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // win rate
        JLabel winRateLabel = new JLabel(String.format("%.2f%%", user.winRate * 100));
        winRateLabel.setFont(FONT);
        winRateLabel.setForeground(rank <= 3 ? SECONDARY_ACCENT : TEXT_COLOR);
        winRateLabel.setHorizontalAlignment(SwingConstants.RIGHT);


        rowPanel.add(rankLabel);
        rowPanel.add(nameLabel);
        rowPanel.add(eloLabel);
        rowPanel.add(winRateLabel);

        return rowPanel;
    }

    private void styleUserRow(JPanel rowPanel, int rank) {
        // Create pixel art style rows
        Color rowColor = rank % 2 == 0 ? PANEL_COLOR : HIGHLIGHT_COLOR;
        rowPanel.setBackground(rowColor);

        // Highlight top 3 rankings with a pixel art styled border
        if (rank <= 3) {
            Border outerBorder = BorderFactory.createMatteBorder(0, 4, 0, 0, getTopRankColor(rank));
            Border innerBorder = BorderFactory.createEmptyBorder(10, 7, 10, 10);
            rowPanel.setBorder(BorderFactory.createCompoundBorder(outerBorder, innerBorder));
        } else {
            rowPanel.setBorder(BorderFactory.createEmptyBorder(10, 11, 10, 10));
        }

        // Add hover effect for rows
        rowPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                rowPanel.setBackground(rowColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                rowPanel.setBackground(rowColor);
            }
        });

        rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
    }

    private JLabel createRankLabel(int rank) {
        // Create pixel art styled rank indicators
        String rankText;
        if (rank == 1) rankText = "♔ " + rank;       // King for 1st place
        else if (rank == 2) rankText = "♕ " + rank;  // Queen for 2nd place
        else if (rank == 3) rankText = "♖ " + rank;  // Rook for 3rd place
        else rankText = String.valueOf(rank);

        JLabel rankLabel = new JLabel(rankText);
        rankLabel.setFont(FONT);
        rankLabel.setForeground(rank <= 3 ? getTopRankColor(rank) : SECONDARY_TEXT_COLOR);

        return rankLabel;
    }

    private Color getTopRankColor(int rank) {
        switch (rank) {
            case 1: return GOLD_COLOR;
            case 2: return SILVER_COLOR;
            case 3: return BRONZE_COLOR;
            default: return SECONDARY_TEXT_COLOR;
        }
    }

    @Override
    protected void assignImages() {
        // Implementation handled in loadGameIcon method
    }

    @Override
    protected void resizeComponents() {
        // Window resize handling if needed
    }

    @Override
    protected void updateScene() {

    }
}