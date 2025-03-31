package game.tic_tac_toe;

import game.Piece;

public abstract class TicTacToePiece extends Piece {
    public static final char SYMBOL_O = 'O';
    public static final char SYMBOL_X = 'X';
    public static final long TEAM_1 = 1;
    public static final long TEAM_2 = 2;

    public TicTacToePiece(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }
}
