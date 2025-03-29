package game.chess.pieces;

import game.chess.ChessPiece;

public class Bishop extends ChessPiece {
    public Bishop(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValidMovementPattern(int toRow, int toCol) {
        int deltaRow = toRow - getRow();
        int deltaCol = toCol - getCol();
        return (Math.abs(deltaRow) == Math.abs(deltaCol) && deltaRow*deltaCol != 0);
    }
}
