package GUI;

import match_making.Game;
import networking.Client;

import javax.swing.*;
import java.awt.*;

/**
 * Top level of the application: OMG!
 */
public class App extends JFrame {
    /**
     * Default icon for the app.
     */
    public static ImageIcon APP_ICON = new ImageIcon("src/GUI/images/avatars/BlueSnorkelAvatar.png");
    /**
     * Default title for the app.
     */
    public static String TITLE = "OMG!";

    /**
     * Not too sure what this is for...
     * TODO: figure out if this is necessary?
     */
    protected static ImageIcon CURRENT_AVATAR;

    /**
     * Title for the login scene.
     */
    public static String LOGIN = "Login";
    /**
     * Title for the create account scene.
     */
    public static String CREATE_ACCOUNT = "Create Account";
    /**
     * Title for the game library scene.
     */
    public static String GAME_LIBRARY = "Game Library";
    /**
     * Title for the leaderboard scene.
     */
    public static String LEADERBOARD = "Leaderboard";
    /**
     * Title for the profile home scene.
     */
    public static String PROFILE_HOME = "Profile Home";
    /**
     * Title for the profile social scene.
     */
    public static String PROFILE_SOCIAL = "Profile Social";
    /**
     * Title for the profile settings scene.
     */
    public static String PROFILE_SETTINGS = "Profile Settings";
    /**
     * Title for the Chess scene.
     * TODO: game scenes probably do not belong in the top level of the app.
     * This may not be changed before the deadline.
     */
    public static String CHESS = "Chess";
    /**
     * Title for the Tic-Tac-Toe scene.
     * TODO: game scenes probably do not belong in the top level of the app.
     * This may not be changed before the deadline.
     */
    public static String TIC_TAC_TOE = "Tic-Tac-Toe";
    /**
     * Title for the Connect Four scene.
     * TODO: game scenes probably do not belong in the top level of the app.
     * This may not be changed before the deadline.
     */
    public static String CONNECT_FOUR = "Connect Four";

    /**
     * The layout for the top level of the application.
     * Helps control being able to swap between scenes without needing to create new scenes or reload everything each time.
     */
    private final CardLayout SCENES;
    /**
     * The top level of the application's interface with the network.
     * TODO: get this integrated
     */
//    private final Client CLIENT;


    public App() {
        super(TITLE);

        SCENES = new CardLayout();
        /*
        TODO: client should have a version of the constructor which does not required parameters,
         as well as a method called "run" to begin connecting to the server.
         This is something that still needs to be done in the networking code.
         */
//        CLIENT = new Client();

        initAppDefaults();

        initScenes();

        this.setVisible(true);
    }

    /**
     * A method to use for swapping to other scenes in the application.
     * @param title the title of the scene to swap to <br> (refer to constant Strings)
     */
    public void showScene(String title) {
        SCENES.show(getContentPane(), title);
    }

    /**
     * Initialize the default configurations for the application.
     */
    private void initAppDefaults() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setBounds(0, 0, screenSize.width, screenSize.height);
        this.setMinimumSize(new Dimension((int) (screenSize.width * 0.50), (int) (screenSize.height * 0.50)));
        this.setIconImage(APP_ICON.getImage());
        this.setBackground(CustomColor.BLUE_1);
        this.setLayout(SCENES);

        CURRENT_AVATAR = APP_ICON;
    }

    /**
     * Initialize the scenes for the application.
     */
    private void initScenes() {
        add(new LoginScene(), LOGIN);
        add(new CreateAccountScene(), CREATE_ACCOUNT);
        add(new GameLibraryScene(), GAME_LIBRARY);
        add(new LeaderboardScene(Game.TicTacToe), LEADERBOARD);
        add(new ProfileHomepageScene(), PROFILE_HOME);
        add(new ProfileSocialScene(), PROFILE_SOCIAL);
        add(new ProfileSettingsScene(), PROFILE_SETTINGS);
        /*
        TODO: it may eventually make more sense for games to be separate from the main application.
         But for now they may remain, and we may not get a chance to change this before the deadline.
         */
        add(new ChessScene(), CHESS);
        add(new TicTacToeScene(), TIC_TAC_TOE);
        add(new ConnectFourScene(), CONNECT_FOUR);

        showScene(GAME_LIBRARY);
    }
}
