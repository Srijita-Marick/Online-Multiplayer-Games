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
        boolean validSpace = false;
        if (Math.abs(endCol - startCol) == 2){
            if (Math.abs(endRow - startRow) == 1){
                validSpace = true;
            }
        }
        if (Math.abs(endRow - startRow) == 2) {
            if (Math.abs(endCol - startCol) == 1) {
                validSpace = true;
            }
        }
        if (validSpace){
            if (targetPiece != null && targetPiece.getOwnerID() == this.getOwnerID()) {
                return false;
            }else if (targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID()){
                return capture(startRow, startCol, endRow, endCol, game);
            }else{
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        ChessPiece myPiece = (ChessPiece) game.getPieceAt(startRow, startCol);
        boolean kingSafe = game.isKingUnderAttack(myPiece.getOwnerID());
        return kingSafe;
    }


}