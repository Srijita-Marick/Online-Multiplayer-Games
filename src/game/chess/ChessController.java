package game.chess;

import game.GameController;
import game.GameModel;

public class ChessController extends GameController {
    public static final int MAX_PLAYERS = 2;

    public ChessController() {
        super(new ChessModel(), MAX_PLAYERS);
    }
}
