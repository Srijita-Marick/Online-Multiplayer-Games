package leaderboard;

import match_making.Game; // This isn't where I'd like it to be, perhaps we move this enum to networking?
import networking.DatabaseManager;
import java.util.Arrays;

public class GameStatistics {
    private final Integer accountID;
    private Integer wins;
    private Integer elo;
    private final DatabaseManager db;
    private Integer gamesPlayed;
    private Integer timePlayed;
    private float winRate;

    /**
     * Construct based on account ID and game. This should only be used on the server side since
     * an object constructed with these parameters requires access to the database.
     * @param accountID Globally unique identifier of a user's account.
     * @param game Identifier of a game.
     */
    public GameStatistics(Integer accountID, Game game, DatabaseManager db) {
        this.accountID = accountID;
        this.db = db;
        if (db != null) {
            wins = db.getGameWins(accountID, game);
            elo = db.getPlayerELO(accountID);
            gamesPlayed =  db.getGamesPlayed(accountID, game);
            timePlayed = db.getTimePlayed(accountID,game);
            if (gamesPlayed > 0 ){
                winRate = ((float)wins) / ((float)gamesPlayed);
            }
        }

    }

    public Integer getWins() {
        // Get the win count for player
        return wins;
    }

    public boolean isFriend(int otherUserID) {
        if (db != null) {
            int[] friends = db.getFriendList(accountID);  // Get the player's friend list and search if the other user is friend
            if (friends != null) {
                return Arrays.stream(friends).anyMatch(id -> id == otherUserID);
            }
        }
        return false;
    }

    public Integer getGamesPlayed() {
        // Get the win count for player
        return gamesPlayed;
    }

    public Integer getTimePlayed() {
        // Get the win count for player
        return timePlayed;
    }

    public float getWinRate(){
        // get winRate
        return winRate;
    }

    public Integer getELO() {
        // get the players elo
        return elo;
    }

    public void setELO(Integer newElo) {
        // updates a players elo
        if (newElo == null || newElo < 0) {
            throw new IllegalArgumentException("ELO must be a non-negative.");
        }

        if (db == null) {
            throw new IllegalStateException("Database is not initialized.");
        }

        db.updatePlayerElo(accountID, newElo);
        this.elo = newElo;  // Update the local field
    }

    protected Integer getAccountID() {
        return accountID;
    }

}
