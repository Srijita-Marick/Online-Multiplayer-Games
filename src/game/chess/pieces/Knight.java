package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Knight extends ChessPiece {
    public Knight(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!game.isValidCoordinate(startRow, startCol) || !game.isValidCoordinate(endRow, endCol)) {
            return false;
        }

        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == null || piece.getOwnerID() != this.getOwnerID() || !(piece instanceof Knight)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }

        int deltaRow = Math.abs(endRow - startRow);
        int deltaCol = Math.abs(endCol - startCol);
        return (deltaRow == 2 && deltaCol == 1) || (deltaRow == 1 && deltaCol == 2);
    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == null || targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }

        game.movePiece(endRow, endCol, this);
        boolean isKingSafe = !game.isKingUnderAttack(this.getOwnerID());
        game.movePiece(startRow, startCol, this);
        game.setPieceAt(endRow, endCol, targetPiece);

        return isKingSafe;
    }

    @Override
    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        ChessPiece originalPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        game.movePiece(endRow, endCol, this);

        boolean isKingSafe = !game.isKingUnderAttack(this.getOwnerID());

        if (!isKingSafe) {
            game.movePiece(startRow, startCol, this);
            game.setPieceAt(endRow, endCol, originalPiece);
            return false;
        }

        return true;
    }
}