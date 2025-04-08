package GUI;

import GUI.Games.Chess;
import GUI.Games.ConnectFour;
import GUI.Games.GameScene;
import GUI.Games.TicTacToe;
import match_making.Game;
import networking.Client;
import networking.server_events.ChatMessageEvent;
import networking.server_events.ServerEventListener;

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
     */
    private Client CLIENT;

    private GameScene currentGame;

    public App() {
        super(TITLE);
        /*
        Initializing graphical stuff.
         */
        SCENES = new CardLayout();
        initAppDefaults();
        initScenes();
        setVisible(true);
        /*
        Connecting to server.

        If you would like the server to leave you alone while testing,
        just comment out the code between these comments and the end of the constructor.

        Alternatively, run the PlatformServerManager in the networking package to run the server on your local machine.
         */
        CLIENT = null;
        while (CLIENT == null) {
            try {
                CLIENT = new Client();
            } catch (Exception e) {
                /*
                This if statement is quite unreadable.
                Basically, it handles asking the user if they would like to attempt to connect to the server again.
                If the user selects no, the application closes.
                If the user selects yes, the application will attempt to connect to the server again.
                 */
                if (
                        JOptionPane.showConfirmDialog(
                                this,
                                "Unable to connect to server. Would you like to retry?",
                                "Error",
                                JOptionPane.YES_NO_OPTION)
                        != JOptionPane.YES_OPTION
                ) {
                    throw new RuntimeException("User gave up on the server :(");
                };
            }
        }
        /*
        End of code for connecting to server.
         */
    }

    /**
     * Gets the Client for communication with the server.
     * @return a reference to the top level of the application's connection point to the server.
     */
    public Client getClient() {
        return CLIENT;
    }

    /**
     * A method to use for swapping to other scenes in the application.
     * @param title the title of the scene to swap to <br> (refer to constant Strings)
     */
    public void showScene(String title) {
        SCENES.show(getContentPane(), title);
    }

    /**
     * Loads a particular game. Will unload all other games.
     * Do not use this to switch views back to an already started game.
     * @param game the game to load
     */
    public void loadGame(Game game) {
        SCENES.removeLayoutComponent(currentGame);
        switch (game) {
            case Chess:
                currentGame = new Chess();
                break;
            case TicTacToe:
                currentGame = new TicTacToe();
                break;
            case ConnectFour:
                currentGame = new ConnectFour();
                break;
            default:
                currentGame = null;
        }
        SCENES.addLayoutComponent(currentGame, game.toString());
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
        // part of LeaderboardScene and ListOfGames
//        add(new Chess(), CHESS);
//        add(new TicTacToe(), TIC_TAC_TOE);
//        add(new ConnectFour(), CONNECT_FOUR);

        showScene(LOGIN);
    }
}
