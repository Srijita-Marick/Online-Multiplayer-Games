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
import java.util.stream.Collectors;

import static networking.MatchDatabaseManager.getPlayerELO;
import static networking.QueueDatabaseManager.*;

public class MatchMaker {
    protected Game game;
    private MatchDatabaseManager matchDB;
    private QueueDatabaseManager queueDB;
    private ProfileDatabaseManager profileDB;
    private ArrayList<Integer> hosts;
    private ArrayList<MatchChallenge> challenges;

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
     * Does not check if a player is already queued for another game.
     *
     * @param player1ID
     *      The ID of the player requesting a match.
     * @return
     *      The GameServerController with both player1 and an opponent. Null if no reasonable
     *      opponent could be found.
     */
    public GameServerController findMatch(int player1ID) {
        int matchingAttempts = getPlayerMatchmakingAttempts(player1ID, game);
        GameStatistics player1 = new GameStatistics(player1ID, game, matchDB, profileDB);

        int[] playersIDList = getAllPlayersInQueue(this.game);
        addPlayerToQueue(player1ID,this.game);

        if (playersIDList.length == 0) {
            addPlayerMatchmakingAttempt(player1ID, game);
            return null;
        }

        System.out.println("Finding Match");

        int ELODifference;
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
        if (opponentID == -1) {
            addPlayerMatchmakingAttempt(player1ID, game);
            return null;
        }

        removePlayerFromQueue(player1ID, game);
        removePlayerFromQueue(opponentID, game);
        setPlayerMatchmakingAttempts(player1ID, game, 0);
        setPlayerMatchmakingAttempts(opponentID, game, 0);

        return getGameController(player1ID, opponentID);
    }

    public void leaveQueue(int playerID) {
        removePlayerFromQueue(playerID, game);
        setPlayerMatchmakingAttempts(playerID, game, 0);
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

    // Ideally this would be accessed via another class that builds itself
    // by accessing the database
    public List<Integer> getHosts() {
        return hosts;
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
            throw new MatchNotFoundException("Failed to find match hosted by " + playerID, playerID);
        }

        GameServerController controller = getGameController(hostID, playerID);
        if (controller == null) {
            return null; //TODO: Possibly also throw an exception here?
        }
        hosts.remove(hostID);
        return controller;
    }

    /**
     * Registers that one player wants to challenge another. Does not restrict how many
     * challenges a user can make or how many times a user can be challenged.
     * @param challengerID ID of the challenging player.
     * @param challengedID ID of the player being challenged.
     */
    public void registerChallenge(int challengerID, int challengedID) {
        challenges.add(new MatchChallenge(challengerID, challengedID));
    }

    public void deregisterChallenge(int challengerID, int challengedID) {
        challenges.removeIf(c
                -> c.getChallengerID() == challengerID && c.getChallengedID() == challengedID);
    }

    public ArrayList<MatchChallenge> getChallengesFor(int challengedID) {
        return (ArrayList<MatchChallenge>) challenges.stream()
                .filter(c -> c.getChallengedID() == challengedID)
                .collect(Collectors.toList());
    }

    public ArrayList<MatchChallenge> getMatchChallengesFrom(int challengerID) {
        return (ArrayList<MatchChallenge>) challenges.stream()
                .filter(c -> c.getChallengerID() == challengerID)
                .collect(Collectors.toList());
    }

    /**
     * Creates the GameServerController to host the match between two players.
     * @param challenge The challenge being accepted.
     * @return A GameServerController that hosts the match for the two players.
     */
    public GameServerController acceptChallenge(MatchChallenge challenge) {
        if (!challenges.contains(challenge))
            throw new MatchNotFoundException("Failed to find challenge from player ID "+ challenge.getChallengerID() + " to " + challenge.getChallengedID(), challenge.getChallengerID());

        GameServerController controller = getGameController(challenge.getChallengerID(), challenge.getChallengedID());
        if (controller == null) {
            return null;
        }

        challenges.remove(challenge);
        return controller;
    }
}
