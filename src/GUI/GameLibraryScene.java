package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameLibraryScene extends Scene {

    private JPanel gameLibraryPanel;
    private JButton chessButton;
    private JButton connectFourButton;
    private JButton ticTacToeButton;
    private JButton profileButton;

    public GameLibraryScene(Window window) {
        window.add(gameLibraryPanel);

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameLibraryPanel.setVisible(false);
                new ProfileScene(window);
            }
        });
        chessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameLibraryPanel.setVisible(false);
                new LeaderboardScene(window, chessButton.getText());
            }
        });
        connectFourButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameLibraryPanel.setVisible(false);
                new LeaderboardScene(window, connectFourButton.getText());
            }
        });
        ticTacToeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameLibraryPanel.setVisible(false);
                new LeaderboardScene(window, ticTacToeButton.getText());
            }
        });
    }

}
