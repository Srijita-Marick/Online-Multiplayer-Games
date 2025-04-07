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
        boolean vertical = false;
        boolean horizontal = false;
        if (deltaRow != 0 && deltaCol != 0){
            return false;
        } else if (deltaRow != deltaCol) {
            return false;
        }
        if (game.isClearPath(startRow, startCol, endRow, endCol, game)){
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
