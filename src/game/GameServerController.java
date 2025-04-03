package game;

import networking.requestMessages.GameState;

import java.util.ArrayList;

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
     * When the game being run by this game server controller started.
     */
    protected final long timeStart;
    /**
     * Boolean that is true while the game is in play.
     */
    protected boolean playing;
    /**
     * The amount of turns played in this game.
     */
    protected int turnsPlayed;

    /**
     * Main constructor.
     * @param model data model of game being played
     * @param maxPlayers max players for the game being played
     */
    public GameServerController(GameModel model, int maxPlayers) {
        this.model = model;
        this.players = new PlayerControllerList(maxPlayers);
        this.turnsPlayed = 0;
        this.timeStart = System.currentTimeMillis();
    }

    /**
     * Is the game still being played? I.e., is the game not over?
     * @return True, iff the game is ongoing.
     */
    @Deprecated
    public boolean isPlaying() {
        return playing;
    }

    /**
     * Get a copy of the game's current board state.
     * @return A two-dimensional array of pieces representing the game's current state.
     */
    @Deprecated
    public Piece[][] getBoard() {
        return model.getBoard();
    }

    /**
     * Get the current state of the game.
     * @return A record object of the game's current state.
     */
    public GameState getGameState() {
        return new GameState(model.getBoard(), players.current().playerID());
    }

    /**
     * For internal use: Stores an exception with the current game state.
     * <p>
     *     This could be useful for allowing the client's to read exception messages.
     * </p>
     * @param error an error to send with the game state
     * @return A record object of the game's current state.
     */
    protected GameState getGameState(Exception error) {
        return new GameState(model.getBoard(), players.current().playerID(), error);
    }

    /**
     * Get the IDs of all players in this game.
     * @return An array list of all player IDs.
     */
    public ArrayList<Integer> getPlayerIDs() {
        var out = new ArrayList<Integer>();
        for (var player : players) {
            out.add(player.playerID());
        }
        return out;
    }

    /**
     * Get the ID of the current player.
     * <p>
     *     (whom should be taking their turn)
     * </p>
     * @return The player's ID.
     */
    @Deprecated
    public Integer getCurrentPlayerID() {
        return players.current().playerID();
    }

    /**
     * This method is responsible for handling input from the server.
     * @param input a record object representing the input
     * @return The game state after processing the input.
     */
    public abstract GameState handleInput(Object input);

    /**
     * This method is responsible for adding a player to the game.
     * @param playerID the ID of the player to add to the game
     */
    public abstract void addPlayer(int playerID);

    /**
     * This method is responsible for removing a player from the game.
     * <p>
     *     This method will probably not be implemented well and is discouraged from being used.
     * </p>
     * @param playerID the ID of the player to remove from the game
     */
    public abstract void removePlayer(int playerID);
}
