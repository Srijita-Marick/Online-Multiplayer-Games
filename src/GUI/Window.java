package GUI;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Window extends JFrame {
    protected static ImageIcon currentAvatar;

    public static String LOGIN = "Login";
    public static String CREATE_ACCOUNT = "Create Account";
    public static String GAME_LIBRARY = "Game Library";
    public static String PROFILE_HOME = "Profile Home";
    public static String PROFILE_SOCIAL = "Profile Social";
    public static String CHESS = "Chess";
    public static String TIC_TAC_TOE = "Tic-Tac-Toe";
    public static String CONNECT_FOUR = "Connect Four";
    public static String TEST = "Test";

    private JPanel rootPanel;
    private CardLayout cardLayout;


    public Window() {
        SwingUtilities.invokeLater(() -> {
            Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

            this.setDefaultCloseOperation(EXIT_ON_CLOSE);
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
            this.setBounds(0, 0, screenSize.width, screenSize.height);
            this.setTitle("OMG!");
            this.setVisible(true);

            currentAvatar = new ImageIcon("src/GUI/images/avatars/GreenSnorkelAvatar.png");

            cardLayout = new CardLayout();
            setLayout(cardLayout);

            JPanel test = new JPanel();
            test.setBackground(Color.GREEN);

            add(new LoginScene(), LOGIN);
            add(new CreateAccountScene(), CREATE_ACCOUNT);
            add(new GameLibraryScene(), GAME_LIBRARY);
            add(new ProfileHomepageScene(), PROFILE_HOME);
            add(new ProfileSocialScene(), PROFILE_SOCIAL);
            add(new ChessScene(), CHESS);
            add(new TicTacToeScene(), TIC_TAC_TOE);
            add(new ConnectFourScene(), CONNECT_FOUR);
            add(test, TEST);
//            pack();
//            setLocationRelativeTo(null);

            cardLayout.show(getContentPane(), LOGIN);

//            for (Component scene : getComponents()) {
//                scene.setVisible(false);
//                if (scene instanceof LoginScene) {
//                    scene.setVisible(true);
//                }
//            }
        });
    }

}
