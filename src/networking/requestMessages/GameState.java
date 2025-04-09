package networking.requestMessages;

import game.GameStatus;
import game.Piece;
import game.PlayerController;
import game.PlayerControllerList;

import java.io.Serializable;

/**
 * A record object for sending a game state.
 * @param board the board's current state
 * @param players all players in the game
 * @param status the current status of the game
 */
public record GameState(Piece[][] board, PlayerControllerList players, GameStatus status) implements Serializable {}
