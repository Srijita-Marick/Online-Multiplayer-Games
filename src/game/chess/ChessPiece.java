package game.chess;

import game.Piece;

public abstract class ChessPiece extends Piece {
    /*
    Example of declaring static characters for piece symbols (to be used in piece constructor).
     */
    private static final char KING_HOLLOW = '♔';
    private static final char QUEEN_HOLLOW = '♕';
    private static final char ROOK_HOLLOW = '♖';
    private static final char BISHOP_HOLLOW = '♗';
    private static final char KNIGHT_HOLLOW = '♘';
    private static final char PAWN_HOLLOW = '♙';

    private static final char KING_SOLID = '♚';
    private static final char QUEEN_SOLID = '♛';
    private static final char ROOK_SOLID = '♜';
    private static final char BISHOP_SOLID = '♝';
    private static final char KNIGHT_SOLID = '♞';
    private static final char PAWN_SOLID = '♟';

    /**
     * The ID of the team that should start at the bottom of the board and go first.
     */
    public static final long TEAM_1 = 1;
    /**
     * The ID of the team that should start at the top of the board and go second.
     */
    public static final long TEAM_2 = 2;

    public ChessPiece(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    public abstract boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game );

    //public abstract boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game);
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValid(startRow, startCol, endRow, endCol, game)) {
            return false;
        }
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == null || targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }
        return true;
    }
}
