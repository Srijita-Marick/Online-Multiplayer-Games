package leaderboard;

import match_making.Game; // This isn't where I'd like it to be, perhaps we move this enum to networking?
import networking.DatabaseManager;
import java.util.Arrays;

public class GameStatistics {
    private final Integer accountID;
    private final Integer wins;
    private Integer elo;
    private final DatabaseManager db;
    private final Integer gamesPlayed;
    private final Integer timePlayed;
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
            this.wins = db.getGameWins(accountID, game);
            this.elo = db.getPlayerELO(accountID);
            this.gamesPlayed = db.getGamesPlayed(accountID, game);
            this.timePlayed = db.getTimePlayed(accountID, game);
        }
        else{
            // defaults if the db is null
            this.wins = 0;
            this.elo = 1000;
            this.gamesPlayed = 0;
            this.timePlayed = 0;
        }

    }

    public Integer getWins() {
        return wins;
    }

    /**
     * Check if the player with whom these statistics are associated is a friend of the other user.
     * @param otherUserID ID of the other user.
     * @return Whether the other user is the friend of the owner of this GameStatistics object.
     */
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
        return gamesPlayed;
    }

    public Integer getTimePlayed() {
        return timePlayed;
    }

    public float getWinRate(){
        if (gamesPlayed > 0 ){
            winRate = ((float)wins) / ((float)gamesPlayed);
        }
        else{
            winRate = 0;
        }
        return winRate;
    }

    public float getLossRate(){
        return 1 - winRate;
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
