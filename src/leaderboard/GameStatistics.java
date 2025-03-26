package leaderboard;

import match_making.Game; // This isn't where I'd like it to be, perhaps we move this enum to networking?

public class GameStatistics {
    private Integer accountID;

    /**
     * Construct based on account ID and game. This should only be used on the server side since
     * an object constructed with these parameters requires access to the database.
     * @param accountID Globally unique identifier of a user's account.
     * @param game Identifier of a game.
     */
    public GameStatistics(Integer accountID, Game game) {

    }

    public Integer getWins() {
        return 0;
    }

    public boolean isFriend(int otherUserID) {
        return false;
    }

    public Integer getELO() {
        return 0;
    }

    public void setELO(Integer newElo) {
    }

    protected Integer getAccountID() {
        return accountID;
    }

}
