package match_making;

import game.GameServerController;
import game.chess.ChessServerController;
import game.connect_four.ConnectFourServerController;
import game.tic_tac_toe.TicTacToeServerController;

import java.util.Arrays;
import java.util.Comparator;

import static networking.DatabaseManager.getPlayersInQueue;

public class MatchMaker {
    protected Game game;
    //TODO: Game ENUM needs to move to game package. This is a temporary location

    /**
     * Basic constructor for MatchMaker
     *
     * @param game
     *      The game that they are playing
     */
    MatchMaker(Game game){
        this.game = game;
    }

    /**
     * Adds the requesting player to the queue and searches for a match. Returns immediately if
     * no match is found. Leaves it up to the client to wait and ask for a match again later.
     *
     * @param player1
     *      The player info
     * @return
     *      The GameServerController with both player1 and an opponent. Null if no reasonable
     *      opponent could be found.
     */
    public GameServerController findMatch(Player player1) {
        int ELODifference = 0;
        int matchingAttempts = 0;
        //TODO: Ideally it would be int matchingAttempts = DatabaseManager.getMatchingAttempts(player1.ID);

        Player[] playersList = getPlayersInQueue();
        //TODO: Use something like DatabaseManager.addToQueue(player1.getID());

        if (playersList == null)
            return null;

        Arrays.sort(playersList, Comparator.comparingInt(Player::getELO));

        System.out.println("Finding Match");

        // There is no loop here, the match making attempts will always stay at 0 when you recall the class
        if (matchingAttempts <= 5) {
            ELODifference = 50 * matchingAttempts;
        }
        else if (matchingAttempts <= 10) {
            ELODifference = 100 * matchingAttempts;
        }
        else {
            ELODifference = 1000 * matchingAttempts;
        }

        GameServerController controller = null;

        Player opponent = getOpponent(player1, playersList, ELODifference);
        if (opponent == null)
            return null;

        switch (game) {
            case Chess -> controller = new ChessServerController();
            case ConnectFour -> controller = new ConnectFourServerController();
            case TicTacToe -> controller = new TicTacToeServerController();
        }
        controller.addPlayer(player1.getID());
        controller.addPlayer(opponent.getID());

        //TODO: Use something like DatabaseManager.removeFromQueue(player1.getID());
        //TODO: Use something like DatabaseManager.removeFromQueue(opponent.getID());

        return controller;
    }

    private Player getOpponent(Player player1, Player[] playersList, int ELODifference) {
        if (playersList[0].getID() != player1.getID()
                && Math.abs(playersList[0].getELO() - player1.getELO()) <= ELODifference) {
            return playersList[0];
        }
        else if (playersList[1].getID() != player1.getID()
                && Math.abs(playersList[1].getELO() - player1.getELO()) <= ELODifference) {
            return playersList[1];
        }
        return null;
    }

    /**
     * Join a match that was already made
     *
     * @param player
     *      The player that join the match
     * @param match
     *      The match that was created
     * @return status
     *      return a boolean statement to networking
     */
    public boolean joinMatch(Player player,Match match){
        //TODO: Check if the match is available
        //Check if match exist in database
        if(MATCHMAKERQUERY.getMatch(match.MATCHID) == null){
            System.out.println("Match does not exist in database");
            //If not create the match in database
            // TODO: Create match
        }
        //TODO: Check if the match has a player

        //TODO: Connect the player to the match via networking

        //TODO: Check if the player has joined the match
        //This is temporary until we can figure out a way to check if we join the match
        boolean MatchJoin = true;
        if (MatchJoin) {
            return true;
        }
        else {
            return false;
        }
    }
}
