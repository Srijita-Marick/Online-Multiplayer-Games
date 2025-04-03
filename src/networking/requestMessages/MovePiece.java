package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for sending requests to move a piece on a game board.
 * @param playerID ID of the player sending the request
 * @param fromRow the current row location of the piece to move
 * @param fromCol the current column location of the piece to move
 * @param toCol the row location of where the player would like to move the piece
 * @param toRow the column location of where the player would like to move the piece
 */
public record MovePiece(Integer playerID, Integer fromRow, Integer fromCol, Integer toCol, Integer toRow) implements Serializable {
}
