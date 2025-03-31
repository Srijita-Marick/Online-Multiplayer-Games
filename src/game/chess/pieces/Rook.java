package game.chess.pieces;

import game.chess.ChessPiece;
import game.GameModel;

public class Rook extends ChessPiece {
    public Rook(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        return startRow == endRow || startCol == endCol;
    }

    @Override
    public boolean toMove(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        int rowStep = (endRow > startRow) ? 1 : (endRow < startRow) ? -1 : 0;
        int colStep = (endCol > startCol) ? 1 : (endCol < startCol) ? -1 : 0;

        int row = startRow + rowStep;
        int col = startCol + colStep;

        while (row != endRow || col != endCol) {
            if (game.getPieceAt(row, col) != null) {
                return false;
            }
            row += rowStep;
            col += colStep;
        }

        ChessPiece targetPiece = game.getPieceAt(endRow, endCol);
        return targetPiece == null || targetPiece.getOwnerID() != this.getOwnerID();
    }

    @Override
    public boolean toCapture(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        int rowStep = (endRow > startRow) ? 1 : (endRow < startRow) ? -1 : 0;
        int colStep = (endCol > startCol) ? 1 : (endCol < startCol) ? -1 : 0;

        int row = startRow + rowStep;
        int col = startCol + colStep;

        while (row != endRow || col != endCol) {
            if (game.getPieceAt(row, col) != null) {
                return false;
            }
            row += rowStep;
            col += colStep;
        }

        ChessPiece targetPiece = game.getPieceAt(endRow, endCol);
        return targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID();
    }
}
