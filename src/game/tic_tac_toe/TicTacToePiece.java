package game.tic_tac_toe;

import game.Piece;

public abstract class TicTacToePiece extends Piece {
    public static char SYMBOL_O = 'O';
    public static char SYMBOL_X = 'X';

    public TicTacToePiece(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    /**
     * TicTacToe pieces cannot be moved, thus this method will always return false.
     * @param toX N/A
     * @param toY N/A
     * @return false boolean value.
     */
    @Override
    public boolean isValidMovementPattern(int toX, int toY) {
        return false;
    }
}
