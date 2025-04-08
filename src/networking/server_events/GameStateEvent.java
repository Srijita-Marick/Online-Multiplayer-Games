package networking.server_events;

import game.Piece;

import java.util.EventObject;

public class GameStateEvent extends EventObject {
    private final Piece[][] board; // An example of how we could store board state here

    /**
     * Constructs a prototypical Event.
     *
     * @param source the object on which the Event initially occurred
     * @throws IllegalArgumentException if source is null
     */
    public GameStateEvent(Object source, Piece[][] board) {
        super(source);
        this.board = board;
    }

    public Piece[][] getBoard() {
        return board;
    }
}
