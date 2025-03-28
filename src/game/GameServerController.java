package game;

/**
 * A class for storing methods which interpret player input and updates the game data model accordingly.
 */
public abstract class GameServerController {
    /**
     * The data model of the game being played.
     */
    protected final GameModel model;
    /**
     * The players in the game.
     */
    protected final PlayerControllerList players;
    /**
     * Boolean that is true while the game is in play.
     */
    private boolean playing;
    /**
     * The amount of turns played in this game.
     */
    private int turnsPlayed;
    /**
     * The amount of time played in this game.
     */
    private long timePlayed;

    public GameServerController(GameModel model, int maxPlayers) {
        this.model = model;
        this.players = new PlayerControllerList(maxPlayers);
    }

    public void run() {
        startGame();
        while (playing) {
            handleInput();
        }
        endGame();
    }

    public boolean isPlaying() {
        return playing;
    }

    /**
     * Get a copy of the game's current board state.
     * @return A two-dimensional array of pieces representing the game's current state.
     */
    public Piece[][] getBoard() {
        return model.getBoard();
    }

    public abstract void addPlayer(long playerID);

    public abstract void removePlayer(long playerID);

    public PlayerController getCurrentPlayer() {
        return players.current();
    }

    public abstract void startGame();

    public abstract void endGame();

    public abstract void handleInput();
}
