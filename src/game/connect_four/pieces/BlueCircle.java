package game.connect_four.pieces;

import game.connect_four.ConnectFourPiece;

public class BlueCircle extends ConnectFourPiece {
    public BlueCircle(int x, int y, char symbol, long ownerID) {
        super( x, y, symbol, ownerID );
    }

    @Override
    public boolean isValidMovementPattern(int toX, int toY) {
        return false;
    }
}
