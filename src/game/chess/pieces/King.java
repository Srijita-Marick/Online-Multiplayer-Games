package game.chess.pieces;

import game.chess.ChessPiece;
import game.GameModel;

public class King extends ChessPiece {
    public King(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    @Override
    public boolean isValid(int toRow, int toCol) {
        int deltaRow = Math.abs(toRow - getRow());
        int deltaCol = Math.abs(toCol - getCol());
        return (deltaRow <= 1 && deltaCol <= 1);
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
