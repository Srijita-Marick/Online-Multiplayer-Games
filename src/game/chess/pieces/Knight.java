package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Knight extends ChessPiece {
    public Knight(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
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
        return targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID();
    }

    @Override
    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        return isValid(startRow, startCol, endRow, endCol, game) && game.getPieceAt(endRow, endCol) == null;
    }
}
