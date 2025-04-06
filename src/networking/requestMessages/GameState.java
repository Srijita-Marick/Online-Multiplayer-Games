package networking.requestMessages;

import game.GameStatus;
import game.Piece;
import game.PlayerController;

import java.io.Serializable;

/**
 * A record object for sending a game state.
 * @param board the board's current state
 * @param currentPlayer the player who should be taking a turn
 */
public record GameState(Piece[][] board, PlayerController currentPlayer, GameStatus status) implements Serializable {
}
