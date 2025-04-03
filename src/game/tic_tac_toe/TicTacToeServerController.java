package game.tic_tac_toe;

import game.GameServerController;
import game.Piece;
import game.PlayerController;
import networking.requestMessages.GameState;
import networking.requestMessages.PlacePiece;

import static game.tic_tac_toe.TicTacToeModel.TEAM_1;
import static game.tic_tac_toe.TicTacToeModel.TEAM_2;
import java.util.HashMap;
import java.util.Map;

public class TicTacToeServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeServerController() {
        super(new TicTacToeModel(), MAX_PLAYERS);
    }

    @Override
    public void addPlayer(int playerID) {
        if (players.size() >= MAX_PLAYERS) {
            throw new IllegalStateException("No more players may join the game.");
        }
        int team;
        if (players.size() % 2 == 0) {
            team = TEAM_1;
        } else {
            team = TEAM_2;
        }
        PlayerController player = new PlayerController(playerID, team);
        if (players.contains(player)) {
            throw new IllegalStateException("Player already joined.");
        }
        players.add(player);
    }

    @Override
    public void removePlayer(int playerID) {
        players.removeIf(player -> player.playerID() == playerID);
    }

    @Deprecated
    public void gameInit() {
        /*
        Network code to initialize server
         */
        /*
        Wait for players to join
         */
    }

    @Deprecated
    public void gameEnd() {
        /*
        Communicate to players that the game is over.
         */
        /*
        Upload game statistics.
         */
        /*
        Shutdown server.
         */
    }

    public Map<long[], Piece[][]> handleInput(long[] inputArray) {
        /*
        Send game state to players.
         */
        /*
        Decides whose turn it is.
        Communicate to that player that it is their turn and await response.
        Should also handle a disconnection/timeout scenario.
         */
        /*
        Handle player input. (action, forfeit, et cetera).
         */
        /*
        Check for win conditions. (this may be handled alongside the previous step)
         */


        //This is for Networking
        Map<long[], Piece[][]> dictionary = new HashMap<>();
        int action = 0; // Default action to send back
        long playerID = 0; // whichever ID we want at the end
        //Make the array with the gamestate and playerID;
        long[] array = {action, playerID};
        //initialize it;
        dictionary.put( array, model.getBoard() );
        /*
        should "return dictionary" be replaced with some kind of network code
        to send the dictionary to the clients?
         */
        return dictionary;
    }

    @Override
    public GameState handleInput(Object input) {
        try {
            switch (input) {
                case PlacePiece action:
                    var player = action.playerID();
                    var row = action.row();
                    var col = action.col();
                    placePiece(player, row, col);
                default:
                    break;
            }
        } catch (Exception e) {
            return getGameState(e);
        }
        return getGameState();
    }

    public void placePiece(Integer player, Integer row, Integer col) {

    }
}
