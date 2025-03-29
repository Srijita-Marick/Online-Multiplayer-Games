package game.chess;

import game.GameModel;

public class ChessModel extends GameModel {
    /**
     * In Chess, we will assume that "rows" represent the rank.
     * <p></p>
     * Indices 0-7 (from-to) in the first Piece[][] dimension are ranks 8-1 (from-to).
     */
    public static final int ROWS = 8;
    /**
     * In Chess, we will assume that "columns" represent the file.
     * <p></p>
     * Indices 0-7 (from-to) in the second Piece[][] dimension are files a-h (from-to).
     */
    public static final int COLUMNS = 8;
    public static final Class<?> PIECE_CLASS = ChessPiece.class;

    public ChessModel() {
        super(new ChessPiece[ROWS][COLUMNS]);
    }

    /**
     * Checks if there is a clear path between two positions
     * if they form a horizontal, vertical, or 45 degree diagonal line.
     * @param fromRow origin row
     * @param fromCol origin column
     * @param toRow destination row
     * @param toCol destination column
     * @return True, iff there is a clear path along the line between the two positions.
     */
    public boolean isClearPath(int fromRow, int fromCol, int toRow, int toCol) {
        int deltaRow = toRow - fromRow;
        int deltaCol = toCol - fromCol;
        // TODO: fill in algorithm for checking if there is a clear path
        return false;
    }
}
