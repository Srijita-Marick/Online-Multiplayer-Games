package game;

/**
 * A class for storing methods which interpret player input and updates the game data model accordingly.
 */
public abstract class GameController {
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

    public GameController(GameModel model, int maxPlayers) {
        this.model = model;
        this.players = new PlayerControllerList(maxPlayers);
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

    public void addPlayer(PlayerController player) {
        /*
        Code to handle a player joining the game and being added to the player controller list.
         */
        players.add(player);
    }

    public void removePlayer(PlayerController player) {
        /*
        Code to handle a player leaving the game and being removed from the player controller list.
         */
        players.remove(player);
    }

    public PlayerController getCurrentPlayer() {
        return players.current();
    }

    //-------------------------------------------------------------------------------------------------
    // Interact | Move | wtv we calling it (Piece we are checking rules of, Where we want to place it)
    // ^ This will then check is valid(piece we are checking)
    // update board method()
    // Then Return this board to Controller/Server

    //!!!!!!!!!!!!!!!!! HEY NETWORKING YOU ARE GETTING YOUR STUFF FROM HERE !!!!!!!!!!!!!!!!!!!!!!
}
