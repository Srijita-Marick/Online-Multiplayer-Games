package GUI;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class ConnectFourScene extends GameScene {
    JPanel panel;

    public ConnectFourScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.GREEN);

        window.add(panel);

        panel.add(createButton("Back", 50, 50, 100, 100, CustomColor.LIGHTPINK));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Back")) {
            new LeaderboardScene((Window) panel.getTopLevelAncestor(), "Connect 4");

        }

        panel.setVisible(false);
    }
}
