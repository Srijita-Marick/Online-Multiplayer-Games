package game;

import networking.messages.GameState;

import java.util.ArrayList;
import java.util.Map;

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
    protected boolean playing;
    /**
     * The amount of turns played in this game.
     */
    protected int turnsPlayed;
    /**
     * When the game being run by this game server controller started.
     */
    protected long timeStart;
    /**
     * When the game being run by this game server controller ended.
     */
    protected long timeEnd;

    public GameServerController(GameModel model, int maxPlayers) {
        this.model = model;
        this.players = new PlayerControllerList(maxPlayers);
    }

    /*

    public void run() {
        gameInit();
        timeStart = System.currentTimeMillis();
        while (playing) {
            gameLoop();
        }
        timeEnd = System.currentTimeMillis();
        gameEnd();
    }

     */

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

    public ArrayList<Integer> getPlayerIDs() {
        var out = new ArrayList<Integer>();
        for (var player : players) {
            out.add(player.playerID());
        }
        return out;
    }

    public abstract GameState handleInput();
}
