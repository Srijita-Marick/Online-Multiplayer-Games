package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class ChessScene extends GameScene {
    JPanel panel;

    public ChessScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.PURPLE);

        window.add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
