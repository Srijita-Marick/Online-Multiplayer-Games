package leaderboard;

import match_making.Game;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;

import java.util.ArrayList;
import java.util.Comparator;

public class Leaderboard {
    private final int accountID;
    private final ArrayList<GameStatistics> playerStats;

    /**
     * A constructor for the server side. Gets all necessary GameStatistics objects using the ID and Game provided.
     * @param accountID Globally unique identifier of a user account.
     * @param game Identifier for a game.
     * @param matchDB Statistics database to get data from.
     * @param profileDB Profile database to get data from.
     */
    public Leaderboard(int accountID, Game game, MatchDatabaseManager matchDB, ProfileDatabaseManager profileDB) {
        this.accountID = accountID;
        var players = profileDB.getFriendList(accountID); // TODO: Currently just using the friends list since that's all the database provides. Hopefully we'll get a method to get all players
        playerStats = new ArrayList<>();
        for (int player : players) {
            playerStats.add(new GameStatistics(player, game, matchDB, profileDB)); // TODO: If a player hasn't played a game before what do we put here instead?
        }
    }

    /**
     * A constructor for the client side. Should be used when reassembling the class after sending over the network.
     * @param accountID Globally unique identifier of a user account.
     * @param list The list of GameStatistics objects that make up the leaderboard.
     */
    public Leaderboard(int accountID, ArrayList<GameStatistics> list) {
        this.accountID = accountID;
        playerStats = list;
    }

    // display related methods: sorting, filtering

    /**
     * Gets underlying list, sorted by wins.
     * @return The underlying list, sorted by wins.
     */
    public ArrayList<GameStatistics> getSortedByWins(boolean greatestToLeast) {
        if (greatestToLeast) playerStats.sort(Comparator.comparingInt(GameStatistics::getWins));
        else playerStats.sort(Comparator.comparingInt(GameStatistics::getWins).reversed());
        return playerStats;
    }

    /**
     * Gets a copy of the underlying list filtered to only include friends of the user.
     * @return A copy of the underlying list filtered to only include friends of the user.
     */
    public ArrayList<GameStatistics> getFilteredByFriends() {
        var output = new ArrayList<>(playerStats);
        output.removeIf((stats) -> !stats.isFriend(accountID));
        return output;
    }
}