package game.tic_tac_toe;

import game.GameServerController;
import game.PlayerController;

import static game.tic_tac_toe.TicTacToeModel.TEAM_1;
import static game.tic_tac_toe.TicTacToeModel.TEAM_2;

public class TicTacToeServerController extends GameServerController {
    private static final int MAX_PLAYERS = 2;

    public TicTacToeServerController() {
        super(new TicTacToeModel(), MAX_PLAYERS);
    }

    @Override
    public void addPlayer(long playerID) {
        if (players.size() >= MAX_PLAYERS) {
            throw new IllegalStateException("No more players may join the game.");
        }
        long team;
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
    public void removePlayer(long playerID) {
        players.removeIf(player -> player.playerID() == playerID);
    }

    @Override
    public void gameInit() {
        /*
        Network code to initialize server
         */
        /*
        Wait for players to join
         */
    }

    @Override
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

    @Override
    public void gameLoop() {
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
    }
}
