package game.tic_tac_toe;

import game.GameServerController;
import game.GameStatus;
import game.PlayerController;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;
import match_making.Game;
import networking.requestMessages.ForfeitMatch;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.PlacePiece;

import static game.tic_tac_toe.TicTacToeModel.TEAM_1;
import static game.tic_tac_toe.TicTacToeModel.TEAM_2;

public class TicTacToeServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;

    public TicTacToeServerController(int[] playerIDs) {
        super(new TicTacToeModel(), MAX_PLAYERS);

        gameType = Game.TicTacToe;

        for (int ID : playerIDs) {
            addPlayer( ID );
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
        PlayerController player = new PlayerController(playerID, team);
        if (this.getPlayerIDs().contains(playerID)) {
            throw new IllegalStateException("Player already joined.");
        }
        players.add(player);
    }

    @Override
    public void removePlayer(int playerID) {
        players.removeIf(player -> player.getPlayerID() == playerID);
    }

    @Override
    public GameState handleInput(GameAction input) {
        if (status != GameStatus.PLAYING) {
            throw new IllegalStateException("The game is over!");
        }
        switch (input.action()) {
            case PlacePiece action -> {
                var player = input.playerID();
                var row = action.row();
                var col = action.col();
                placePiece(player, row, col);
            }
            case ForfeitMatch action_ -> {
                var player = input.playerID();
                forfeitMatch(player);
            }
            default -> throw new IllegalArgumentException("Invalid action " + input);
        }
        if (turnsPlayed >= 9 && status == GameStatus.PLAYING) {
            this.timeEnd = System.currentTimeMillis();
            status = GameStatus.DRAW;
        }
        return getGameState();
    }

    private void placePiece(Integer player, Integer row, Integer col) {
        if (!player.equals(players.current().getPlayerID())) {
            throw new IllegalStateException("It is not your turn!");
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

    private void forfeitMatch(Integer player) {
        if (player.equals(players.current().getPlayerID())) {
            players.next();
        }
        this.timeEnd = System.currentTimeMillis();
        status = GameStatus.WIN;
    }
}
