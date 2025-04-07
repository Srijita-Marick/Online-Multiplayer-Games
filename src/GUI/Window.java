package GUI;

import match_making.Game;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    public static ImageIcon APP_ICON = new ImageIcon("src/GUI/images/avatars/BlueSnorkelAvatar.png");
    public static String TITLE = "OMG!";

    protected static ImageIcon CURRENT_AVATAR;

    public static String LOGIN = "Login";
    public static String CREATE_ACCOUNT = "Create Account";
    public static String GAME_LIBRARY = "Game Library";
    public static String PROFILE_HOME = "Profile Home";
    public static String PROFILE_SOCIAL = "Profile Social";
    public static String PROFILE_SETTINGS = "Profile Settings";
    public static String CHESS = "Chess";
    public static String TIC_TAC_TOE = "Tic-Tac-Toe";
    public static String CONNECT_FOUR = "Connect Four";
    public static String LEADERBOARD = "Leaderboard";
    public static String TEST = "Test";

    private final CardLayout SCENES;


    public Window() {
        super(TITLE);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setBounds(0, 0, screenSize.width, screenSize.height);
        this.setIconImage(APP_ICON.getImage());
        this.setBackground(CustomColor.BLUE_1);

        CURRENT_AVATAR = APP_ICON;

        SCENES = new CardLayout();
        setLayout(SCENES);

        JPanel test = new JPanel();
        test.setBackground(Color.GREEN);

        add(new LoginScene(), LOGIN);
        add(new CreateAccountScene(), CREATE_ACCOUNT);
        add(new GameLibraryScene(), GAME_LIBRARY);
        add(new LeaderboardScene(Game.TicTacToe), LEADERBOARD);
        add(new ProfileHomepageScene(), PROFILE_HOME);
        add(new ProfileSocialScene(), PROFILE_SOCIAL);
        add(new ProfileSettingsScene(), PROFILE_SETTINGS);
        add(new ChessScene(), CHESS);
        add(new TicTacToeScene(), TIC_TAC_TOE);
        add(new ConnectFourScene(), CONNECT_FOUR);
        add(test, TEST);

        showScene(LOGIN);

        this.setVisible(true);
    }

    /**
     * A method to use for swapping to other scenes in the application.
     * @param title the title of the scene to swap to <br> (refer to constant Strings)
     */
    public void showScene(String title) {
        SCENES.show(getContentPane(), title);
    }
}
