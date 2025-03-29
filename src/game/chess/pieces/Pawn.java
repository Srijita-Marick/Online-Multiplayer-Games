package game.chess.pieces;

import game.chess.ChessPiece;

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
    public boolean isValidMovementPattern(int toRow, int toCol) {
        int deltaRow = toRow - getRow();
        int deltaCol = toCol - getCol();
        // make sure piece does not change file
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

    /**
     * Should be used if a pawn is attempting to capture a piece.
     * @param toRow The row position of the desired location for the piece.
     * @param toCol The column position of the desired location for the piece.
     * @return True, iff the change in position would adhere to the pawn's attack pattern.
     */
    public boolean isValidAttackPattern(int toRow, int toCol) {
        int deltaRow = toRow - getRow();
        int deltaCol = toCol - getCol();
        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;
        int fileChangingDistance = Math.abs(deltaCol);
        return (rankAdvancingDisplacement == 1 && fileChangingDistance == 1);
    }

    /**
     * Get the rank advancing direction of the pawn.
     * @return An integer that may be multiplied with a rank displacement
     * to get the displacement relative to the piece's advancing direction.
     * <p></p>
     * Example:
     * <pre>
     *     if advancing direction * rank displacement > 0, then the piece is moving "forwards".
     * </pre>
     * <pre>
     *     if advancing direction * rank displacement < 0, then the piece is moving "backwards".
     * </pre>
     */
    public int getRankAdvancingDirection() {
        return switch ((int) getOwnerID()) {
            case (int) ChessPiece.TEAM_1 -> -1;
            case (int) ChessPiece.TEAM_2 -> 1;
            default -> 0;
        };
    }
}
