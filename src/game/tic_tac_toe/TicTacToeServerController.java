package game.tic_tac_toe;

import game.GameServerController;
import game.GameStatus;
import game.Piece;
import game.PlayerController;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;
import networking.requestMessages.GameAction;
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
    public GameState handleInput(GameAction input) {
        try {
            switch (input.action()) {
                case PlacePiece action:
                    var player = input.playerID();
                    var row = action.row();
                    var col = action.col();
                    placePiece(player, row, col);
                    TicTacToeModel m = (TicTacToeModel) model;
                    if (m.isWin(row, col)) {
                        status = GameStatus.WIN;
                        break;
                    }
                    players.next();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid action " + input);
            }
        } catch (Exception e) {
            return getGameState(e);
        }
        return getGameState();
    }

    private void placePiece(Integer player, Integer row, Integer col) {
        if (!player.equals(players.current().playerID())) {
            throw new IllegalStateException("Current player's turn: " + players.current().playerID());
        }
        switch(players.current().ownerID()) {
            case TEAM_1:
                model.placePiece(row, col, new X());
                break;
            case TEAM_2:
                model.placePiece(row, col, new O());
                break;
            default:
                /*
                This case should not be reached.
                 */
                status = GameStatus.DRAW;
                throw new IllegalStateException("Anomalous owner ID: " + players.current().ownerID());
        }
    }
}
