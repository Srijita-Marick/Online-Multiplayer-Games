package game.chess.pieces;

import game.chess.ChessPiece;

public class King extends ChessPiece {
    public King(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValidMovementPattern(int toRow, int toCol) {
        int deltaRow = toRow - getRow();
        int deltaCol = toCol - getCol();
        int sum = Math.abs(deltaRow) + Math.abs(deltaCol);
        return (sum == 1 || (sum == 2 && deltaRow*deltaCol == 0));
    }
}
