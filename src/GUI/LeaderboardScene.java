package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LeaderboardScene extends Scene {
    private JPanel panel;

    public LeaderboardScene(Window window, String gameName) {
        panel = createPanel(0, 0, 1920, 1080, CustomColor.LIGHTPINK);

        window.add(panel);
        panel.add(createButton("Back", 50, 50, 100, 100, CustomColor.WHITE));
        panel.add(createButton("Start " + gameName, 450, 300, 500, 500, CustomColor.WHITE));

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Back")) {
            new GameLibraryScene((Window) panel.getTopLevelAncestor());

        } else if (button.getText().equals("Start Chess")) {
            new ChessScene((Window) panel.getTopLevelAncestor());

        } else if (button.getText().equals("Start Tic Tac Toe")) {
            new TicTacToeScene((Window) panel.getTopLevelAncestor());

        } else if (button.getText().equals("Start Connect 4")) {
            new ConnectFourScene((Window) panel.getTopLevelAncestor());

        }


        panel.setVisible(false);

    }
}
