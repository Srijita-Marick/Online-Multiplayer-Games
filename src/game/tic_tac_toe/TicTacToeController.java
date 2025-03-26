package game.tic_tac_toe;

import game.GameController;
import game.PlayerController;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;

public class TicTacToeController extends GameController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeController(PlayerController p1, PlayerController p2) {
        super(new TicTacToeModel(), MAX_PLAYERS);
        addPlayer(p1);
        addPlayer(p2);
    }

    public void placePiece(int x, int y) throws Exception {
        if (!model.isValidCoordinate(x, y)) {
            throw new IllegalArgumentException("(" + x + ", " + y + ") is not a valid coordinate.");
        }
        TicTacToePiece piece;
        if (getCurrentPlayer() == players.get(0)) {
            piece = new X(x, y, 0);
        } else if (getCurrentPlayer() == players.get(1)) {
            piece = new O(x, y, 1);
        } else {
            throw new Exception("Undefined player error???");
        }
        model.setPieceAt(x, y, piece);
        players.next();
        //return the updated board maybe for networking
    }
}
