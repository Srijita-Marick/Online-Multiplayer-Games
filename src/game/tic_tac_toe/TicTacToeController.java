package game.tic_tac_toe;

import game.GameController;

public class TicTacToeController extends GameController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeController() {
        super(new TicTacToeModel(), MAX_PLAYERS);
    }
}
