package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class King extends ChessPiece {
    public King(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);

    }
    public boolean hasMoved = false;
    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!game.isValidCoordinate(endRow, endCol)) return false;
        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == null || piece.getOwnerID() != this.getOwnerID()) return false;
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) return false;
        return Math.abs(endRow - startRow) <= 1 && Math.abs(endCol - startCol) <= 1;
    }

    @Override
    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) return false;
        hasMoved = true;
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        ChessPiece originalPiece = (ChessPiece) game.getPieceAt(startRow, startCol);

        game.setPieceAt(endRow, endCol, originalPiece);
        game.setPieceAt(startRow, startCol, null);

        boolean isKingUnderAttack = game.isKingUnderAttack(this.getOwnerID());

        if (isKingUnderAttack) {
            game.setPieceAt(startRow, startCol, originalPiece);
            game.setPieceAt(endRow, endCol, targetPiece);
            System.out.println("Move not allowed: King is under attack!");
            return false;
        }

        return true;
    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) return false;

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == null || targetPiece.getOwnerID() == this.getOwnerID()) return false;

        ChessPiece originalPiece = (ChessPiece) game.getPieceAt(startRow, startCol);
        game.setPieceAt(endRow, endCol, originalPiece);
        game.setPieceAt(startRow, startCol, null);

        boolean isKingUnderAttack = game.isKingUnderAttack(this.getOwnerID());

        if (isKingUnderAttack) {
            game.setPieceAt(startRow, startCol, originalPiece);
            game.setPieceAt(endRow, endCol, targetPiece);
            System.out.println("Capture not allowed: King is under attack!");
            return false;
        }

        return true;
    }
}
