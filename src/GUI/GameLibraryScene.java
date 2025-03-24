package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class GameLibraryScene extends Scene {

    private JPanel panel;
    public GameLibraryScene(Window window) {
        panel = createPanel(0, 0, screenSize.width, screenSize.height, CustomColor.LIGHTORANGE);

        window.add(panel);

        panel.add(createButton("Profile", 900, 50, 100, 100, CustomColor.LIGHTGREEN));
        panel.add(createButton("Chess", 250, 500, 200, 100, CustomColor.LIGHTGREEN));
        panel.add(createButton("Tic Tac Toe", 550, 500, 200, 100, CustomColor.LIGHTGREEN));
        panel.add(createButton("Connect 4", 850, 500, 200, 100, CustomColor.LIGHTGREEN));


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();

        if (button.getText().equals("Profile")) {
            new ProfileScene((Window) panel.getTopLevelAncestor());

        } else if (button.getText().equals("Chess")) {
            new LeaderboardScene((Window) panel.getTopLevelAncestor(), "Chess");

        } else if (button.getText().equals("Tic Tac Toe")) {
            new LeaderboardScene((Window) panel.getTopLevelAncestor(), "Tic Tac Toe");

        } else if (button.getText().equals("Connect 4")) {
            new LeaderboardScene((Window) panel.getTopLevelAncestor(), "Connect 4");

        }

        panel.setVisible(false);
    }
}
