package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

public class Pawn extends ChessPiece {

    public Pawn(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    public boolean isFirstMove() {
        return switch ((int) getOwnerID()) {
            case (int) TEAM_1 -> getRow() == 6; // row 6 = rank 2
            case (int) TEAM_2 -> getRow() == 1; // row 1 = rank 7
            default -> false;
        };
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;

        if (deltaCol != 0) {
            return false;
        }

        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;

        if (isFirstMove()) {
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
    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!game.isValidCoordinate(endRow, endCol)) {
            return false;
        }

        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;
        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;
        int fileChangingDistance = Math.abs(deltaCol);

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);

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
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValidAttackPattern(startRow, startCol, endRow, endCol)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        return targetPiece != null && targetPiece.getOwnerID() != this.getOwnerID();
    }
}
