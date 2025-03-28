package leaderboard;

import match_making.Game;
import networking.DatabaseManager;

/**
 * Stores information to create a match and calculate statistics from, after a match is complete.
 */
public class MatchInfo {
    private final Game game;
    private final int player1ID;
    private final int player2ID;
    private int winnerID;
    private boolean completed;
    private int numberMoves;
    private long timePlayed;

    /**
     * Gets the system-wide ID of a game. For example Chess would have a separate ID from Checkers.
     * @return Globally unique identifier for a game.
     */
    public Game getGameID() {
        return game;
    }

    public int getPlayer1ID() {
        return player1ID;
    }

    public int getPlayer2ID() {
        return player2ID;
    }

    public int getWinnerID() {
        return winnerID;
    }

    public boolean wasCompleted() {
        return completed;
    }

    public int getNumberMoves() {
        return numberMoves;
    }

    public long getTimePlayed() {
        return timePlayed;
    }

    public void setWinnerID(int winnerID) {
        this.winnerID = winnerID;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setNumberMoves(int numberMoves) {
        this.numberMoves = numberMoves;
    }

    public void setTimePlayed(long timePlayed) {
        this.timePlayed = timePlayed;
    }

    /**
     * Construct the info for a match that has not been completed. This should be given to game
     * logic to use throughout the game, and returned from game logic populated with end of game
     * data.
     * @param player1ID Globally unique identifier of player one. Same as account identifier.
     * @param player2ID Globally unique identifier of player two. Same as account identifier.
     * @param game Game that this info is for.
     */

    //
    public MatchInfo(int player1ID, int player2ID, Game game) {
        this.player1ID = player1ID;
        this.player2ID = player2ID;
        this.game = game;
    }
    public MatchInfo(String matchID, Game game, DatabaseManager db){
        //do after leaderbaord
        int winnerID = db.getWinningPlayerOfMatch(matchID);
        var OutComeOfGame = db.getOutcomeOfMatch(matchID);
        real type var    rename to real names = db.getPlayersOfMatch(matchID);
        var TypeOfGame = db.getMatchGameType(matchID);
    }


}
