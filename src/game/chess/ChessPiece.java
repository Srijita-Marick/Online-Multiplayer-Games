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

    public ChessPiece(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }
}
