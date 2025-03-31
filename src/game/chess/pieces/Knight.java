package game.chess.pieces;

import game.chess.ChessPiece;
import game.GameModel;

public class Knight extends ChessPiece {
    public Knight(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int toRow, int toCol) {
        int deltaRow = Math.abs(toRow - getRow());
        int deltaCol = Math.abs(toCol - getCol());
        return (deltaRow == 2 && deltaCol == 1) || (deltaRow == 1 && deltaCol == 2);
    }

    @Override
    public boolean toMove(int toRow, int toCol, GameModel game) {
        if (!isValid(toRow, toCol) || !game.isValidCoordinate(toRow, toCol)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(toRow, toCol);
        return targetPiece == null || targetPiece.getOwnerID() != this.getOwnerID();
    }
}
