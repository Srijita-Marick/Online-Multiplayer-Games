package game.tic_tac_toe.pieces;

import game.tic_tac_toe.TicTacToePiece;

public class O extends TicTacToePiece {
    public O(int x, int y, long ownerID) {
        super(x, y, TicTacToePiece.SYMBOL_O, ownerID);
    }
}
