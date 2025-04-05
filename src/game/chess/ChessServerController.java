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
        /*
        TODO: implement method
         */
    }

    public Map<long[], Piece[][]> handleInput(long[] inputArray) {
        //This is for Networking
        Map<long[], Piece[][]> dictionary = new HashMap<>();
        int action = 0; // Default action to send back
        long playerID = 0; // whichever ID we want at the end
        //Make the array with the gamestate and playerID;
        long[] array = {action, playerID};
        //initialize it;
        dictionary.put( array, model.getBoard() );
        return dictionary;
    }
}
