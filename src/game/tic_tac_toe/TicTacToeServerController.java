package game.tic_tac_toe;

import game.GameServerController;
import game.Piece;
import game.PlayerController;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;

import java.util.HashMap;
import java.util.Map;

import static game.tic_tac_toe.TicTacToePiece.TEAM_1;
import static game.tic_tac_toe.TicTacToePiece.TEAM_2;

public class TicTacToeServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeServerController() {
        super(new TicTacToeModel(), MAX_PLAYERS);
    }

    public void placePiece(int row, int col) throws Exception {
        if (!model.isValidCoordinate(row, col)) {
            throw new IllegalArgumentException("(" + row + ", " + col + ") is not a valid coordinate.");
        }
        TicTacToePiece piece = switch ((int) getCurrentPlayer().getOwnerID()) {
            case (int) TEAM_1 -> new X(row, col);
            case (int) TEAM_2 -> new O(row, col);
            default -> throw new Exception("Player " + getCurrentPlayer().getPlayerID() + " does not have a valid owner ID: " + getCurrentPlayer().getOwnerID());
        };
        model.setPieceAt(row, col, piece);
        players.next();
        //return the updated board maybe for networking
    }

    @Override
    public void addPlayer(long playerID) {

    }

    @Override
    public void removePlayer(long playerID) {

    }

    @Override
    public void gameInit() {

    }

    @Override
    public void gameEnd() {

    }

    @Override
    public Map<long[], Piece[][]> gameLoop() {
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
