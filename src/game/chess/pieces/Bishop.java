package game.chess.pieces;

import game.chess.ChessPiece;
import game.GameModel;

public class Bishop extends ChessPiece {
    public Bishop(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int toRow, int toCol) {
        int deltaRow = toRow - getRow();
        int deltaCol = toCol - getCol();
        return Math.abs(deltaRow) == Math.abs(deltaCol);
    }

    @Override
    public boolean toMove(int toRow, int toCol, GameModel game) {
        if (!isValid(toRow, toCol) || !game.isValidCoordinate(toRow, toCol)) {
            return false;
        }

        int rowStep = (toRow > getRow()) ? 1 : -1;
        int colStep = (toCol > getCol()) ? 1 : -1;
        int row = getRow() + rowStep;
        int col = getCol() + colStep;

        while (row != toRow && col != toCol) {
            if (game.getPieceAt(row, col) != null) {
                return false;
            }
            row += rowStep;
            col += colStep;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(toRow, toCol);
        return targetPiece == null || targetPiece.getOwnerID() != this.getOwnerID();
    }
}
