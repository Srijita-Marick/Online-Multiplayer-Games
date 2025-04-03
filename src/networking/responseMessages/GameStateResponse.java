package networking.responseMessages;

import game.Piece;

import java.io.Serializable;

public record GameStateResponse(Piece[][] pieces) implements Serializable {
}
