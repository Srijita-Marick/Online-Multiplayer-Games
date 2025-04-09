package leaderboard;

import match_making.Game;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.ToIntFunction;

import static org.junit.jupiter.api.Assertions.*;


public class LeaderboardTest {
    private MatchDatabaseManager testDb;
    private ProfileDatabaseManager profDb;
    private Game game;
    private final int accountID = 123;

    private GameStatistics player1;
    private GameStatistics player2;
    private GameStatistics player3;

    @BeforeEach
    void setUp() {
        testDb = new MatchDatabaseManager();
        profDb = new ProfileDatabaseManager();
        game = Game.Chess;

        player1 = new GameStatistics(1, game, testDb, profDb);
        player2 = new GameStatistics(2, game, testDb, profDb);
        player3 = new GameStatistics(3, game, testDb, profDb);

        player1.setELO(1000);
        player2.setELO(1200);
        player3.setELO(1100);
    }

    @Test
    void testClientConstructorStoresCorrectData() {
        ArrayList<GameStatistics> list = new ArrayList<>();
        list.add(player1);
        list.add(player2);

        Leaderboard leaderboard = new Leaderboard(accountID, list);
        ArrayList<GameStatistics> result = leaderboard.getDate();

        assertEquals(2, result.size());
        assertEquals(player1, result.get(0));
        assertEquals(player2, result.get(1));
    }

    @Test
    void testGetSortedByDescendingELO() {
        ArrayList<GameStatistics> list = new ArrayList<>();
        list.add(player1);
        list.add(player2);
        list.add(player3);

        Leaderboard leaderboard = new Leaderboard(accountID, list);

        Leaderboard sorted = leaderboard.getSortedBy(false, GameStatistics::getELO);
        ArrayList<GameStatistics> result = sorted.getDate();

        assertEquals(player2, result.get(0)); // 1200
        assertEquals(player3, result.get(1)); // 1100
        assertEquals(player1, result.get(2)); // 1000
    }

    @Test
    void testGetSortedByAscendingELO() {
        ArrayList<GameStatistics> list = new ArrayList<>();
        list.add(player2);
        list.add(player1);
        list.add(player3);

        Leaderboard leaderboard = new Leaderboard(accountID, list);

        Leaderboard sorted = leaderboard.getSortedBy(true, GameStatistics::getELO);
        ArrayList<GameStatistics> result = sorted.getDate();

        assertEquals(player1, result.get(0)); // 1000
        assertEquals(player3, result.get(1)); // 1100
        assertEquals(player2, result.get(2)); // 1200
    }

    @Test
    void testGetFilteredByFriends() {
        // Simulate friendship behavior by overriding isFriend using an anonymous class
        GameStatistics friend = new GameStatistics(10, game, testDb, profDb) {
            @Override
            public boolean isFriend(int id) {
                return true;
            }
        };

        GameStatistics stranger = new GameStatistics(11, game, testDb, profDb) {
            @Override
            public boolean isFriend(int id) {
                return false;
            }
        };

        ArrayList<GameStatistics> list = new ArrayList<>();
        list.add(friend);
        list.add(stranger);

        Leaderboard leaderboard = new Leaderboard(accountID, list);
        Leaderboard filtered = leaderboard.getFilteredByFriends();

        ArrayList<GameStatistics> result = filtered.getDate();

        assertEquals(1, result.size());
        assertEquals(friend, result.get(0));
    }

    @Test
    void testGetDateReturnsOriginalList() {
        ArrayList<GameStatistics> list = new ArrayList<>();
        list.add(player1);
        list.add(player2);

        Leaderboard leaderboard = new Leaderboard(accountID, list);
        assertEquals(list, leaderboard.getDate());
    }
}
