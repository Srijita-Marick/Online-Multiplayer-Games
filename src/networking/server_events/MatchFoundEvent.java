package networking.server_events;

import networking.requestMessages.GameState;

import java.util.EventObject;

public class MatchFoundEvent extends EventObject {
    private GameState gameState;
    /**
     * Constructs a prototypical Event.
     *
     * @param source the object on which the Event initially occurred
     * @throws IllegalArgumentException if source is null
     */
    public MatchFoundEvent(Object source, GameState startingState) {
        super(source);
        this.gameState = startingState;
    }

    public GameState getGameState() {
        return gameState;
    }
}
