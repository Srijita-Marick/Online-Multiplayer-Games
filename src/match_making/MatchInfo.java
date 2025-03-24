package match_making;

/**
 * Stores information to create a match and calculate statistics from, after a match is complete.
 */
public class MatchInfo {
    private long gameID;
    private long player1ID;
    private long player2ID;
    private long winnerID;
    private boolean completed;
    private int numberMoves;
    private long timePlayed;

    /**
     * Gets the system-wide ID of a game. For example Chess would have a separate ID from Checkers.
     * @return Globally unique identifier for a game.
     */
    public long getGameID() {
        return gameID;
    }

    public long getPlayer1ID() {
        return player1ID;
    }

    public long getPlayer2ID() {
        return player2ID;
    }

    public long getWinnerID() {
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

    public void setWinnerID(long winnerID) {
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
     */
    public MatchInfo(long player1ID, long player2ID) {
        this.player1ID = player1ID;
        this.player2ID = player2ID;
    }

}
