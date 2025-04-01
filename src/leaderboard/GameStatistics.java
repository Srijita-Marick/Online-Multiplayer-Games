package leaderboard;

import match_making.Game; // This isn't where I'd like it to be, perhaps we move this enum to networking?
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;

import java.util.Arrays;

import static networking.MatchDatabaseManager.getGameWins;
import static networking.MatchDatabaseManager.getPlayerELO;

public class GameStatistics {
    private final Integer accountID;
    private final Integer wins;
    private Integer elo;
    private final Integer gamesPlayed;
    private final Integer timePlayed;
    private float winRate;

    /**
     * Construct based on account ID and game. This should only be used on the server side since
     * an object constructed with these parameters requires access to the database.
     * @param accountID Globally unique identifier of a user's account.
     * @param game Identifier of a game.
     */
    public GameStatistics(Integer accountID, Game game) {
        this.accountID = accountID;
        this.wins = getGameWins(accountID, game);
        this.elo = getPlayerELO(accountID, game);
        this.gamesPlayed = MatchDatabaseManager.getGamesPlayed(accountID, game);
        this.timePlayed = MatchDatabaseManager.getTimePlayed(accountID, game);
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
        int[] friends = ProfileDatabaseManager.getFriendList(accountID);  // Get the player's friend list and search if the other user is friend
        return Arrays.stream(friends).anyMatch(id -> id == otherUserID);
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

        this.elo = newElo;  // Update the local field
    }

    protected Integer getAccountID() {
        return accountID;
    }

}
