package game.chess.pieces;

import game.chess.ChessPiece;

public class Rook extends ChessPiece {
    public Rook(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValidMovementPattern(int toRow, int toCol) {
        return false;
    }
}
