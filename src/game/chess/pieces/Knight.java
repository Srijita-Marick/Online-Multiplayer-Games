package game.chess.pieces;

import game.chess.ChessPiece;

public class Knight extends ChessPiece {
    public Knight(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValidMovementPattern(int toRow, int toCol) {
        int deltaRow = toRow - getRow();
        int deltaCol = toCol - getCol();
        return (Math.abs(deltaRow) + Math.abs(deltaCol) == 3 && deltaRow*deltaCol != 0);
    }
}
