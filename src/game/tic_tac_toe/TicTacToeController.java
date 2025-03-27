package game.tic_tac_toe;

import game.GameController;
import game.PlayerController;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;

import static game.tic_tac_toe.TicTacToePiece.TEAM_1;
import static game.tic_tac_toe.TicTacToePiece.TEAM_2;

public class TicTacToeController extends GameController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeController(PlayerController p1, PlayerController p2) {
        super(new TicTacToeModel(), MAX_PLAYERS);
        addPlayer(p1);
        addPlayer(p2);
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
}
