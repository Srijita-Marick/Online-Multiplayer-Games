package game.chess;

import game.GameServerController;

public class ChessServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;

    public ChessServerController() {
        super(new ChessModel(), MAX_PLAYERS);
    }

    @Override
    public void addPlayer(long playerID) {

    }

    @Override
    public void removePlayer(long playerID) {

    }

    @Override
    public void startGame() {

    }

    @Override
    public void endGame() {

    }

    @Override
    public void handleInput() {

    }
}
