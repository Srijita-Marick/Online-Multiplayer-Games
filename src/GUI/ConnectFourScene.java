package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class ConnectFourScene extends GameScene {
    JPanel panel;

    public ConnectFourScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.GREEN);

        window.add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
