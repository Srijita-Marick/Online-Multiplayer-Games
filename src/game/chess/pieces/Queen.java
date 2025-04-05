package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Queen extends ChessPiece {
    public Queen(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!game.isValidCoordinate(startRow, startCol) || !game.isValidCoordinate(endRow, endCol)) {
            return false;
        }

        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == null || piece.getOwnerID() != this.getOwnerID() || !(piece instanceof Queen)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }
        int deltaRow = Math.abs(endRow - startRow);
        int deltaCol = Math.abs(endCol - startCol);
        return (deltaRow == 0 || deltaCol == 0 || deltaRow == deltaCol);
    }

//    @Override
//    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
//        if (!isValid(startRow, startCol, endRow, endCol, game)) {
//            return false;
//        }
//
//        int rowStep = (endRow > startRow) ? 1 : (endRow < startRow) ? -1 : 0;
//        int colStep = (endCol > startCol) ? 1 : (endCol < startCol) ? -1 : 0;
//
//        int row = startRow + rowStep;
//        int col = startCol + colStep;
//
//        while (row != endRow || col != endCol) {
//            if (game.getPieceAt(row, col) != null) {
//                return false;
//            }
//            row += rowStep;
//            col += colStep;
//        }
//
//        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
//        if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) {
//            return false;
//        }
//
//        if (game.isKingUnderAttack( this.getOwnerID())) {
//            return false;
//        }
//
//        return true;
//    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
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

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == null || targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }

        if (game.isKingUnderAttack( this.getOwnerID())) {
            return false;
        }

        return true;
    }
}
