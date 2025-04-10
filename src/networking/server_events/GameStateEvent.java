package networking.server_events;

import game.Piece;
import networking.requestMessages.GameState;

import java.util.EventObject;

public class GameStateEvent extends EventObject {
    private GameState gameState; // An example of how we could store board state here
    private String winner;

    /**
     * Constructs a prototypical Event.
     *
     * @param source the object on which the Event initially occurred
     * @throws IllegalArgumentException if source is null
     */
    public GameStateEvent(Object source, GameState gameState, String winner) {
        super(source);
        this.gameState = gameState;
        this.winner = winner;
    }

    public GameState getGameState() {
        return gameState;
    }

    public String getWinner() {
        return winner;
    }
}
