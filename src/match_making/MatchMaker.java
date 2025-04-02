package match_making;

import game.GameServerController;
import game.chess.ChessServerController;
import game.connect_four.ConnectFourServerController;
import game.tic_tac_toe.TicTacToeServerController;

import java.util.*;

import static networking.QueueDatabaseManager.getAllPlayersInQueue;
import static networking.QueueDatabaseManager.addPlayerToQueue;
import static networking.MatchDatabaseManager.getPlayerELO;
import static networking.QueueDatabaseManager.removePlayerFromQueue;

public class MatchMaker {
    protected Game game;
    //TODO: Game ENUM needs to move to game package. This is a temporary location

    /**
     * Basic constructor for MatchMaker
     *
     * @param game
     *      The game that they are playing
     */
    public MatchMaker(Game game){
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

        int[] playersIDList = getAllPlayersInQueue(this.game);
        //TODO: Use something like DatabaseManager.addToQueue(player1.getID());
        addPlayerToQueue(player1.getID(),this.game);

        if (playersIDList == null)
            return null;

        System.out.println("Finding Match");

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

        Player opponent = getOpponent(player1, playersIDList, ELODifference);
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
        removePlayerFromQueue(player1.getID(),this.game);
        //TODO: Use something like DatabaseManager.removeFromQueue(opponent.getID());
        removePlayerFromQueue(opponent.getID(),this.game);

        return controller;
    }

    /**
     * Get the most suitable opponent from the list of potential player
     *
     * @param player1
     *      The player class for the searching player
     * @param playersIDList
     *      The list of ID of player in the Queue
     * @param ELODifference
     *      The allowed ELO difference between the opponent and the searching player
     * @return Player Class
     */
    private Player getOpponent(Player player1, int[] playersIDList, int ELODifference) {
        if (playersIDList.length == 0){
            return null;
        }else {
            int mostSuitableOpponentID = playersIDList[0];
            for (int i = 0; i < playersIDList.length; i++) {
                int currentOpponentID = playersIDList[i];
                if (Math.abs(getPlayerELO(currentOpponentID, this.game) - player1.getELO(this.game)) <= ELODifference &&
                    Math.abs(getPlayerELO(currentOpponentID, this.game) - player1.getELO(this.game)) <=
                    Math.abs(getPlayerELO(mostSuitableOpponentID, this.game) - player1.getELO(this.game))) {
                    mostSuitableOpponentID = currentOpponentID;
                }
            }
            return new Player(mostSuitableOpponentID);
        }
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
