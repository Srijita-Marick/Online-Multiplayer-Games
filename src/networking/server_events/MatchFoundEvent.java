package networking.server_events;

import networking.requestMessages.GameState;

import java.util.EventObject;

public class MatchFoundEvent extends EventObject {
    /**
     * Constructs a prototypical Event.
     *
     * @param source the object on which the Event initially occurred
     * @throws IllegalArgumentException if source is null
     */
    public MatchFoundEvent(Object source, GameState startingState) {
        super(source);
    }
}
