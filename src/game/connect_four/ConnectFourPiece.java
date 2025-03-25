package game.connect_four;

import game.Piece;

public abstract class ConnectFourPiece extends Piece {
    public ConnectFourPiece(int x, int y, char symbol, long ownerID) {
        super( x, y, symbol, ownerID );
    }
    //Tostring, add in each sub class R B
}
