package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Bishop extends ChessPiece {

    public Bishop(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;
        return Math.abs(deltaRow) == Math.abs(deltaCol);
    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        return targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID();
    }

    @Override
    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        int rowStep = (endRow > startRow) ? 1 : -1;
        int colStep = (endCol > startCol) ? 1 : -1;
        int row = startRow + rowStep;
        int col = startCol + colStep;

        while (row != endRow || col != endCol) {
            if (game.getPieceAt(row, col) != null) {
                return false;
            }
            row += rowStep;
            col += colStep;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        return targetPiece == null || targetPiece.getOwnerID() != this.getOwnerID();
    }
}
