package match_making;

import game.GameServerController;
import game.chess.ChessServerController;
import game.connect_four.ConnectFourServerController;
import game.tic_tac_toe.TicTacToeServerController;
import leaderboard.GameStatistics;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import networking.QueueDatabaseManager;

import java.util.*;

import static networking.QueueDatabaseManager.getAllPlayersInQueue;
import static networking.QueueDatabaseManager.addPlayerToQueue;
import static networking.MatchDatabaseManager.getPlayerELO;
import static networking.QueueDatabaseManager.removePlayerFromQueue;

public class MatchMaker {
    protected Game game;
    private MatchDatabaseManager matchDB;
    private QueueDatabaseManager queueDB;
    private ProfileDatabaseManager profileDB;
    private ArrayList<Integer> hosts;
    private Map<Integer,Integer> challenges;
    //TODO: Game ENUM needs to move to game package. This is a temporary location

    /**
     * Basic constructor for MatchMaker
     *
     * @param game
     *      The game that they are playing
     */
    MatchMaker(Game game, MatchDatabaseManager matchDB, QueueDatabaseManager queueDB, ProfileDatabaseManager profileDB){
        this.game = game;
        this.matchDB = matchDB;
        this.queueDB = queueDB;
        this.profileDB = profileDB;
    }

    /**
     * Adds the requesting player to the queue and searches for a match. Returns immediately if
     * no match is found. Leaves it up to the client to wait and ask for a match again later.
     *
     * @param player1ID
     *      The ID of the player requesting a match.
     * @return
     *      The GameServerController with both player1 and an opponent. Null if no reasonable
     *      opponent could be found.
     */
    public GameServerController findMatch(int player1ID) {
        int ELODifference = 0;
        int matchingAttempts = 0;
        //TODO: Ideally it would be int matchingAttempts = DatabaseManager.getMatchingAttempts(player1.ID);
        GameStatistics player1 = new GameStatistics(player1ID, game, matchDB, profileDB);

        int[] playersIDList = getAllPlayersInQueue(this.game);
        addPlayerToQueue(player1ID,this.game);

        if (playersIDList.length == 0)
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

        int opponentID = getOpponent(player1, playersIDList, ELODifference);
        if (opponentID == -1)
            return null;

        GameServerController controller = getGameController(player1ID, opponentID);

        removePlayerFromQueue(player1ID,this.game);
        removePlayerFromQueue(opponentID,this.game);

        return controller;
    }

    /**
     * Get the first suitable opponent from the list of potential player
     *
     * @param player1
     *      The player class for the searching player
     * @param playersIDList
     *      The list of ID of player in the Queue
     * @param ELODifference
     *      The allowed ELO difference between the opponent and the searching player
     * @return The player who will serve as the opponent. Null if no suitable player found.
     */
    private int getOpponent(GameStatistics player1, int[] playersIDList, int ELODifference) {
        if (playersIDList.length == 0) {
            return -1;
        }
        else {
            int opponentID = playersIDList[0];
            boolean opponentFound = false;
            for (int i = 0; i < playersIDList.length && !opponentFound; i++) {
                int currentOpponentID = playersIDList[i];
                opponentID = currentOpponentID;
                opponentFound = Math.abs(getPlayerELO(currentOpponentID, this.game) - player1.getELO()) <= ELODifference;
            }

            if (opponentFound)
                return opponentID;
            else
                return -1;
        }
    }

    private GameServerController getGameController(int player1ID, int player2ID) {
        GameServerController controller;
        switch (game) {
            case Chess -> controller = new ChessServerController();
            case ConnectFour -> controller = new ConnectFourServerController();
            case TicTacToe -> controller = new TicTacToeServerController();
            default -> {
                return null;
            }
        }
        controller.addPlayer(player1ID);
        controller.addPlayer(player2ID);
        return controller;
    }

    public void hostMatch(int playerID) {
        hosts.add(playerID);
    }

    public void unhostMatch(int playerID) {
        hosts.remove(playerID);
    }

    /**
     * Join a match that was already made. When we refer to "hosting" a match this does not mean
     * it is running on the client's device. Rather, it means the client initiated the match.
     * This method does not ask the host whether they want the other player to join.
     *
     * @param playerID
     *      The ID of the player that is joining the match
     * @param hostID
     *      The ID of the player hosting the match.
     * @return status
     *      return a boolean statement to networking
     */
    public GameServerController joinMatch(int playerID, int hostID){
        if (!hosts.contains(hostID)) {
            System.out.println("Join match failed: The host ID " + hostID + " could not be found in the list of lobbies.");
            return null; // TODO: Perhaps this should throw an exception?
        }

        GameServerController controller = getGameController(hostID, playerID);
        if (controller == null) {
            return null; //TODO: Possibly also throw an exception here?
        }
        hosts.remove(hostID);
        return controller;
    }

    public void registerChallenge(int challengerID, int challengedID) {
        challenges.put(challengerID, challengedID);
    }

    public void deregisterChallenge(int challengerID, int challengedID) {
        challenges.remove(challengerID, challengedID);
    }

    /**
     * Creates the GameServerController to host the match between two players.
     * @param challengerID The ID of the player challenging another.
     * @param challengedID The ID of the player being challenged.
     * @return A GameServerController that hosts the match for the two players.
     */
    public GameServerController acceptChallenge(int challengerID, int challengedID) {
        if (challenges.get(challengerID) != challengedID) {
            return null;
        }

        GameServerController controller = getGameController(challengerID, challengedID);
        if (controller == null) {
            return null;
        }

        challenges.remove(challengerID, challengedID);
        return controller;
    }
}
