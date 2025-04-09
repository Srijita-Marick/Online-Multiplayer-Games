package GUI;

import GUI.Games.Chess;
import GUI.Games.ConnectFour;
import GUI.Games.TicTacToe;
import match_making.Game;
import networking.Client;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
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

    // Using the ocean color palette
    private final Color BACKGROUND_COLOR = CustomColor.DARK_BLUE_2;
    private final Color PANEL_COLOR = CustomColor.DARK_BLUE_1;
    private final Color ACCENT_COLOR = CustomColor.BLUE_1;
    private final Color SECONDARY_ACCENT = CustomColor.GREEN_1;
    private final Color TEXT_COLOR = CustomColor.WHITE_1;
    private final Color SECONDARY_TEXT_COLOR = CustomColor.WHITE_2;
    private final Color HIGHLIGHT_COLOR = CustomColor.GREEN_2;
    private final Color BUTTON_COLOR = CustomColor.BLUE_1;
    private final Color POSITIVE_BUTTON_COLOR = CustomColor.GREEN_2;

    public LeaderboardScene(Game selectedGame, Client client) {
        super(client);
        initializeComponents(selectedGame);
        setupListeners(selectedGame);
        createDummyUsers(20);
        displayUsers(selectedGame);
    }

    private void initializeComponents(Game selectedGame) {
        setupMainPanel();
        JPanel headerPanel = createHeaderPanel(selectedGame);
        JPanel containerPanel = createContentContainerPanel(selectedGame);
        JPanel footerPanel = createFooterPanel();

        // Add all sections to main panel
        leaderboardPanel.add(headerPanel, BorderLayout.NORTH);
        leaderboardPanel.add(containerPanel, BorderLayout.CENTER);
        leaderboardPanel.add(footerPanel, BorderLayout.SOUTH);

        this.add(leaderboardPanel);
        this.setPreferredSize(new Dimension(800, 600));
//        this.pack();
//        this.setLocationRelativeTo(null);
    }

    private void setupMainPanel() {
        // Initialize main panel with border layout
        leaderboardPanel = new JPanel(new BorderLayout(20, 20));
        leaderboardPanel.setBackground(BACKGROUND_COLOR);
        leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
    }

    private JPanel createHeaderPanel(Game selectedGame) {
        // Create header panel for game title and back button
        JPanel headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setOpaque(false);

        // Set up game name label with modern styling
        gameNameLabel = new JLabel(selectedGame + " Leaderboard");
        gameNameLabel.setFont(new Font("Montserrat", Font.BOLD, 36));
        gameNameLabel.setForeground(TEXT_COLOR);

        // Create back button with icon
        backButton = createStyledButton("← Back", BUTTON_COLOR);

        // Add game name and back button to header
        headerPanel.add(gameNameLabel, BorderLayout.CENTER);
        headerPanel.add(backButton, BorderLayout.WEST);

        return headerPanel;
    }

    private JPanel createContentContainerPanel(Game selectedGame) {
        // Create a container panel with rounded corners
        JPanel containerPanel = new JPanel(new BorderLayout(0, 15));
        containerPanel.setBackground(PANEL_COLOR);
        containerPanel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 10, 10, 10),
                new LineBorder(ACCENT_COLOR, 1, true)
        ));

        // Create leaderboard content panel
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setOpaque(false);

        // Create user list panel
        userListPanel = createUserListPanel();

        // Create styled scroll pane for user list
        usersArea = createScrollPane(userListPanel);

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
        });
    }

    private JPanel createFooterPanel() {
        // Create footer with start game button
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footerPanel.setOpaque(false);

        startGameButton = createStyledButton("Start Game", POSITIVE_BUTTON_COLOR);
        startGameButton.setFont(new Font("Montserrat", Font.BOLD, 16));
        footerPanel.add(startGameButton);

        return footerPanel;
    }

    private JPanel createTableHeader() {
        JPanel headerPanel = new JPanel(new GridLayout(1, 3));
        headerPanel.setBackground(HIGHLIGHT_COLOR);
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

        // Add hover effect
        addButtonHoverEffect(button, bgColor);

        return button;
    }

    private void addButtonHoverEffect(JButton button, Color baseColor) {
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(baseColor);
            }
        });
    }

    private void setupListeners(Game selectedGame) {
//        backButton.addActionListener(e -> {
//            leaderboardPanel.setVisible(false);
//            new GameLibraryScene();
//        });

        startGameButton.addActionListener(e -> {
//            leaderboardPanel.setVisible(false);
            switch (selectedGame) {
                case Chess -> new Chess(client);
                case TicTacToe -> new TicTacToe(client);
                case ConnectFour -> new ConnectFour(client);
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

    private void displayUsers(Game selectedGame) {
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

    private JPanel createUserRow(User user, int rank, Game selectedGame) {
        JPanel rowPanel = new JPanel(new GridLayout(1, 3));

        // Apply styling based on rank
        styleUserRow(rowPanel, rank);

        // Rank label with medal emoji for top 3
        JLabel rankLabel = createRankLabel(rank);

        // Username label
        JLabel nameLabel = new JLabel(user.getUsername());
        nameLabel.setFont(new Font("Montserrat", Font.PLAIN, 14));
        nameLabel.setForeground(TEXT_COLOR);

        // Score label
        JLabel scoreLabel = new JLabel(String.valueOf(user.getGameScore(selectedGame)));
        scoreLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        scoreLabel.setForeground(TEXT_COLOR);
        scoreLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        rowPanel.add(rankLabel);
        rowPanel.add(nameLabel);
        rowPanel.add(scoreLabel);

        return rowPanel;
    }

    private void styleUserRow(JPanel rowPanel, int rank) {
        // Alternating row colors for better readability
        rowPanel.setBackground(rank % 2 == 0 ? PANEL_COLOR : CustomColor.BLUE_2);

        // Highlight top 3 rankings with a subtle left border
        if (rank <= 3) {
            rowPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 3, 0, 0, getTopRankColor(rank)),
                    BorderFactory.createEmptyBorder(10, 7, 10, 10)
            ));
        } else {
            rowPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        }

        rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
    }

    private JLabel createRankLabel(int rank) {
        // Determine badge for top 3
        String rankText = String.valueOf(rank);
        if (rank == 1) rankText = "🥇 " + rankText;
        else if (rank == 2) rankText = "🥈 " + rankText;
        else if (rank == 3) rankText = "🥉 " + rankText;

        JLabel rankLabel = new JLabel(rankText);
        rankLabel.setFont(new Font("Montserrat", Font.BOLD, 14));
        rankLabel.setForeground(rank <= 3 ? getTopRankColor(rank) : SECONDARY_TEXT_COLOR);

        return rankLabel;
    }

    private Color getTopRankColor(int rank) {
        switch (rank) {
            case 1: return CustomColor.LIGHTORANGE; // Gold
            case 2: return CustomColor.GRAY;        // Silver
            case 3: return CustomColor.ORANGE;      // Bronze
            default: return SECONDARY_TEXT_COLOR;
        }
    }

    @Override
    protected void initializeComponents() {
        /*
        TODO: optional?
        to make code neater
         */
    }

    @Override
    protected void setupListeners() {
        /*
        TODO: optional?
        to make code neater
         */
    }

    @Override
    protected void assignImages() {
        // TODO: optional?
    }

    @Override
    protected void resizeComponents() {

    }
}