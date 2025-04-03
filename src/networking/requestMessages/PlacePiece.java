package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for sending requests to place a piece somewhere on a game board.
 * @param playerID ID of the player sending the request
 * @param row the row location to place the piece
 * @param col the column location to place the piece
 */
public record PlacePiece(Integer playerID, Integer row, Integer col) implements Serializable {
}
