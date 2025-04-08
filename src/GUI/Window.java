package GUI;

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

            currentAvatar = new ImageIcon("src/GUI/images/avatars/GreenSnorkelAvatar.png");
            new ListOfGames();

            // new LoginScene(this);
            //new CreateAccountScene(this);
            new GameLibraryScene(this);
            //new ProfileHomepageScene(this);
            //new ProfileSocialScene(this);
            //new ChessScene(this);
            // new TicTacToeScene(this);
            //new ConnectFourScene(this);


        });
    }

}
