package GUI;

import match_making.Game;
import profile.ProfileSettings;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    protected static ImageIcon currentAvatar;

    public Window() {
        SwingUtilities.invokeLater(() -> {
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

            this.setDefaultCloseOperation(EXIT_ON_CLOSE);
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
            this.setBounds(0, 0, screenSize.width, screenSize.height);
            this.setTitle("OMG!");
            this.setVisible(true);

            //new LoginScene(this);
            //new CreateAccountScene(this);
            //new GameLibraryScene(this);
            new ProfileHomepageScene(this);
            //new ProfileSocialScene(this);
            //new ChessScene(this);
            //new TicTacToeScene(this);
            //new ConnectFourScene(this);
        });
    }

    /*
    public void setCurrentAvatar(String path) {
        currentAvatar = new ImageIcon(path);
    }

    public ImageIcon getCurrentProfileIMage() {
        return currentAvatar;
    }

     */
}
