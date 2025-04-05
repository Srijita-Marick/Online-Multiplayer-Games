package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Rook extends ChessPiece {
    public Rook(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }
    public boolean hasMoved = false;
    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {

        // TODO when this returns true .... after it has been  remade it needs to set this boolean
        hasMoved = true;
        return startRow == endRow || startCol == endCol;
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
//        if (game.isKingUnderAttack(this.getOwnerID())) {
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

        if (game.isKingUnderAttack(this.getOwnerID())) {
            return false;
        }
        hasMoved = true;
        return true;
    }
}
