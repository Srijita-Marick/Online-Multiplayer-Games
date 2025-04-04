package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class King extends ChessPiece {
    public King(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    }
    public boolean hasMoved = false;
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
        if (Math.abs(endRow - startRow) <= 1 && Math.abs(endCol - startCol) <= 1){
            if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) {
                return false;
            }else if (targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID()) {
                return capture(startRow, startCol, endRow, endCol, game);
            }else {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (game.isKingUnderAttack()) {
            System.out.println("Capture not allowed: King is under attack!");
            return false;
        }

        return true;
    }
}
