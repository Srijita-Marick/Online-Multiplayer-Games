package game.chess.pieces;

import game.GameModel;
import game.chess.ChessModel;
import game.chess.ChessPiece;

public class King extends ChessPiece {
    public King(int x, int y, char symbol, long ownerID) {
        super( x, y, symbol, ownerID );
    }
    public boolean hasMove = false;

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!game.isValidCoordinate(endRow, endCol)) {
            return false;
        }
        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == null || piece.getOwnerID() != this.getOwnerID() || !(piece instanceof King)) {
            return false;
        }
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (Math.abs(endRow - startRow) <= 1 && Math.abs(endCol - startCol) <= 1){
            if (targetPiece != GameModel.NO_PIECE && targetPiece.getOwnerID() == this.getOwnerID()) {
                return false;
            }else if (targetPiece != GameModel.NO_PIECE && targetPiece.getOwnerID() != this.getOwnerID()) {
                return capture(startRow, startCol, endRow, endCol, game);
            }else {
                hasMove = true;
                return true;
            }
        }
        return false;
    }
    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == GameModel.NO_PIECE || targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }
        if (game.isKingUnderAttack(this.getOwnerID())) {
            System.out.println("Capture not allowed: King is under attack!");
            return false;
        }
        hasMove = true;
        return true;
    }

}
