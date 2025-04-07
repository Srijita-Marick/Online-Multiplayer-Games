package game.chess;

import game.GameServerController;
import game.Piece;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;

import java.util.HashMap;
import java.util.Map;

public class ChessServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;

    public ChessServerController() {
        super(new ChessModel(), MAX_PLAYERS);
    }

    @Override
    public void addPlayer(int playerID) {

    }

    @Override
    public void removePlayer(int playerID) {

    }

    @Override
    public GameState handleInput(GameAction input) {
        return null;
        //if for move returns false, try again so hand back same ID otherwise new idea players.next
        //if for forfeit // return other plays id, and set status to win
        // if draw // set status to draw
        /*
        TODO: implement method
         */
        //Check all game states and move
        //

    }
}
