package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LeaderboardScene extends Scene {

    private JPanel leaderboardPanel;
    private JButton startGameButton;
    private JButton backButton;

    public LeaderboardScene(Window window, String selectedGame) {
        window.add(leaderboardPanel);

        startGameButton.setText(selectedGame);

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
                JButton button = (JButton) e.getSource();

                if (button.getText().equals("Chess")) {
                    new ChessScene(window);

                } else if (button.getText().equals("Tic Tac Toe")) {
                    new TicTacToeScene(window);

                } else if (button.getText().equals("Connect 4")) {
                    new ConnectFourScene(window);

                }
            }
        });
    }

}
