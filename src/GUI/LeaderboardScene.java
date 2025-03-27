package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LeaderboardScene extends Scene {

    private JPanel leaderboardPanel;
    private JButton startGameButton;
    private JButton backButton;
    private JScrollPane usersArea;
    private JLabel gameNameLabel;
    private final JPanel userListPanel; // Panel inside usersArea
    private ArrayList<User> users = new ArrayList<>();


    public LeaderboardScene(Window window, String selectedGame) {
        window.add(leaderboardPanel);
        startGameButton.setText("Start " + selectedGame);
        gameNameLabel.setText(selectedGame);
        // label size make it bigger and bold italic
        gameNameLabel.setFont(new Font("Serif", Font.ITALIC, 40));

        userListPanel = new JPanel();
        userListPanel.setLayout(new BoxLayout(userListPanel, BoxLayout.Y_AXIS));
        usersArea.setViewportView(userListPanel); // Attach to scroll pane


        createDummyUsers(20);
        displayUsers(selectedGame);


        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                leaderboardPanel.setVisible(false);
                new GameLibraryScene(window);
            }
        });


        startGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                leaderboardPanel.setVisible(false);
                switch (selectedGame) {
                    case "Chess" -> new ChessScene(window);
                    case "Tic Tac Toe" -> new TicTacToeScene(window);
                    case "Connect 4" -> new ConnectFourScene(window);
                }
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

    private void createUIComponents() {
        // TODO: place custom component creation code here

    }
}
