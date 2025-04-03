package networking.requestMessages;

import game.Piece;

import java.io.Serializable;

/**
 * A record object for sending a game state.
 * @param board the board's current state
 * @param currentPlayerID the ID of the player who should be taking a turn
 * @param error the last error thrown in the game
 */
public record GameState(Piece[][] board, Integer currentPlayerID, Exception error) implements Serializable {
    public GameState(Piece[][] board, Integer currentPlayerID) {
        this(board, currentPlayerID, null);
    }
}
