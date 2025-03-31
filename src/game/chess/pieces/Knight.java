package game.chess.pieces;

import game.chess.ChessPiece;

import game.GameModel;

public class Knight extends ChessPiece {
    public Knight(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        int deltaRow = Math.abs(endRow - startRow);
        int deltaCol = Math.abs(endCol - startCol);
        return (deltaRow == 2 && deltaCol == 1) || (deltaRow == 1 && deltaCol == 2);
    }

    @Override
    public boolean toCapture(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        return targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID();
    }

    @Override
    public boolean toMove(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        return isValid(startRow, startCol, endRow, endCol, game) && game.getPieceAt(endRow, endCol) == null;
    }
}
