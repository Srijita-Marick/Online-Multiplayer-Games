package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Bishop extends ChessPiece {
    public Bishop(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!game.isValidCoordinate(endRow, endCol)) {
            return false;
        }
        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == null || piece.getOwnerID() != this.getOwnerID()) {
            return false;
        }
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID()) {
            return capture(startRow, startCol, endRow, endCol, game);
        }

        if (!game.isValidCoordinate(startRow, startCol) || !game.isValidCoordinate(endRow, endCol)) {
            return false;
        }

        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == null || piece.getOwnerID() != this.getOwnerID() || !(piece instanceof Bishop)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }

        int deltaRow = Math.abs(endRow - startRow);
        int deltaCol = Math.abs(endCol - startCol);
        if (deltaRow != deltaCol) {
            return false;
        }

        int rowDirection = (endRow - startRow) > 0 ? 1 : -1;
        int colDirection = (endCol - startCol) > 0 ? 1 : -1;
        int row = startRow + rowDirection;
        int col = startCol + colDirection;

        while (row != endRow && col != endCol) {
            if (game.getPieceAt(row, col) != null) {
                return false;
            }
            row += rowDirection;
            col += colDirection;
        }

        return true;
    }
    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {

        return true;
    }
}