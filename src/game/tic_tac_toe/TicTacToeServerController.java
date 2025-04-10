package game.tic_tac_toe;

import game.GameServerController;
import game.GameStatus;
import game.PlayerController;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;
import leaderboard.MatchInfo;
import match_making.Game;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.PlacePiece;

import static game.tic_tac_toe.TicTacToeModel.TEAM_1;
import static game.tic_tac_toe.TicTacToeModel.TEAM_2;

public class TicTacToeServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeServerController(int[] arrsPlayer) {
        super(new TicTacToeModel(), MAX_PLAYERS);
        for (int j : arrsPlayer) {
            addPlayer( j );
        }
    }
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

        // check that no existing players have the same ID
        for (PlayerController player: players){
            if (player.getPlayerID()==playerID){
                throw new IllegalStateException("Player already joined.");
            }
        }

        // if all the checks have been passed, then we can add a new player object to "players"
        PlayerController player = new PlayerController(playerID, team);
        players.add(player);
    }

    @Override
    public void removePlayer(int playerID) {
        players.removeIf(player -> player.getPlayerID() == playerID);
    }



    @Override
    public GameState handleInput(GameAction input) {
            switch (input.action()) {
                case PlacePiece action:
                    var player = input.playerID();
                    var row = action.row();
                    var col = action.col();
                    placePiece(player, row, col);
                    players.next();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid action " + input);
            }
        return getGameState();
    }

    private void placePiece(Integer player, Integer row, Integer col) {
        if (!player.equals(players.current().getPlayerID())) {
            throw new IllegalStateException("Current player's turn: " + players.current().getPlayerID());
        }
        switch(players.current().getOwnerID()) {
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
                this.timeEnd = System.currentTimeMillis();
                status = GameStatus.DRAW;
                throw new IllegalStateException("Anomalous owner ID: " + players.current().getOwnerID());
        }
        TicTacToeModel m = (TicTacToeModel) model;
        if (m.isWin(row, col)) {
            this.timeEnd = System.currentTimeMillis();
            status = GameStatus.WIN;
        } else {
            players.next();
            this.turnsPlayed++;
        }
    }
}
