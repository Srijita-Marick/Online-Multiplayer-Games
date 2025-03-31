package game.chess.pieces;

import game.chess.ChessPiece;
import game.GameModel;

public class Pawn extends ChessPiece {
    private boolean firstMove;

    public Pawn(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
        firstMove = true;
    }

    public boolean isFirstMove() {
        return firstMove;
    }

    public void setFirstMove(boolean firstMove) {
        this.firstMove = firstMove;
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;

        if (deltaCol != 0) {
            return false;
        }

        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;

        if (firstMove) {
            return (rankAdvancingDisplacement == 1 || rankAdvancingDisplacement == 2);
        }
        return (rankAdvancingDisplacement == 1);
    }

    public boolean isValidAttackPattern(int startRow, int startCol, int endRow, int endCol) {
        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;
        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;
        int fileChangingDistance = Math.abs(deltaCol);

        return (rankAdvancingDisplacement == 1 && fileChangingDistance == 1);
    }

    public int getRankAdvancingDirection() {
        return switch ((int) getOwnerID()) {
            case (int) ChessPiece.TEAM_1 -> -1;
            case (int) ChessPiece.TEAM_2 -> 1;
            default -> 0;
        };
    }

    @Override
    public boolean toMove(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        if (!game.isValidCoordinate(endRow, endCol)) {
            return false;
        }

        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;
        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;
        int fileChangingDistance = Math.abs(deltaCol);

        ChessPiece targetPiece = game.getPieceAt(endRow, endCol);

        if (fileChangingDistance == 0) {
            if (rankAdvancingDisplacement == 1 && targetPiece == null) {
                return true;
            }
            if (rankAdvancingDisplacement == 2 && isFirstMove() && targetPiece == null &&
                    game.getPieceAt(startRow + rankAdvancingDirection, startCol) == null) {
                return true;
            }
        }

        if (rankAdvancingDisplacement == 1 && fileChangingDistance == 1 && targetPiece != null &&
                targetPiece.getOwnerID() != this.getOwnerID()) {
            return true;
        }

        return false;
    }

    @Override
    public boolean toCapture(int startRow, int startCol, int endRow, int endCol, GameModel game) {
        if (!isValidAttackPattern(startRow, startCol, endRow, endCol)) {
            return false;
        }

        ChessPiece targetPiece = game.getPieceAt(endRow, endCol);
        return targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID();
    }
}
