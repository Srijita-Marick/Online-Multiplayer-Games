package game.chess.pieces;

import game.chess.ChessPiece;
import game.GameModel;

public class Queen extends ChessPiece {
    public Queen(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int toRow, int toCol) {
        int deltaRow = Math.abs(toRow - getRow());
        int deltaCol = Math.abs(toCol - getCol());
        return (deltaRow == 0 || deltaCol == 0 || deltaRow == deltaCol);
    }

    @Override
    public boolean toMove(int toRow, int toCol, GameModel game) {
        if (!isValid(toRow, toCol) || !game.isValidCoordinate(toRow, toCol)) {
            return false;
        }

        int rowStep = (toRow > getRow()) ? 1 : (toRow < getRow()) ? -1 : 0;
        int colStep = (toCol > getCol()) ? 1 : (toCol < getCol()) ? -1 : 0;

        int row = getRow() + rowStep;
        int col = getCol() + colStep;

        while (row != toRow || col != toCol) {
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
