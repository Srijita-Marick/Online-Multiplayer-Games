package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class TicTacToeScene extends GameScene {
    JPanel panel;

    public TicTacToeScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.BLUE);

        window.add(panel);

        panel.add(createButton("Back", 50, 50, 100, 100, CustomColor.GREEN));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Back")) {
            new LeaderboardScene((Window) panel.getTopLevelAncestor(), "Tic Tac Toe");

        }

        panel.setVisible(false);
    }
}