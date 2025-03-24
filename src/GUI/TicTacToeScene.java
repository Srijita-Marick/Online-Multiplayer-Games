package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class TicTacToeScene extends GameScene {
    JPanel panel;

    public TicTacToeScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.BLUE);

        window.add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}