package networking.responseMessages;

import game.Piece;

import java.io.Serializable;

/**
 * A record object for game state update response from the server
 *
 * @param pieces updated board of pieces to be returned in a 2D array
 */
public record GameStateResponse(Piece[][] pieces) implements Serializable,Response {
}
