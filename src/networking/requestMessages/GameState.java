package networking.requestMessages;

import game.Piece;

import java.io.Serializable;

/**
 * A record object for sending a game state.
 * @param board The board's current state
 * @param currentPlayerID The ID of the player who should be taking a turn
 */
public record GameState(Piece[][] board, Integer currentPlayerID) implements Serializable {
}
