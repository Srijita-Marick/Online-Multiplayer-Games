package GUI;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    public Window() {
        SwingUtilities.invokeLater(() -> {
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

            this.setDefaultCloseOperation(EXIT_ON_CLOSE);
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
            this.setBounds(0, 0, screenSize.width, screenSize.height);
            this.setTitle("OMG!");
            this.setVisible(true);

            new LoginScene(this);
//            new TicTacToeScene(this);
        });
    }
}
