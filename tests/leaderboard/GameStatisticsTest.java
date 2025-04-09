package leaderboard;


import match_making.Game;
import networking.MatchDatabaseManager;
import networking.MatchDatabaseManager;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameStatisticsTest {
    private MatchDatabaseManager testDb;
    private ProfileDatabaseManager profDb;
    private GameStatistics stats;
    private final Integer accountID = 123;
    private final Game game = Game.Chess;

    @BeforeEach
    void setUp() {
        testDb = new MatchDatabaseManager();
        stats = new GameStatistics(accountID, game, testDb, profDb);
    }

    @Test
    void testSetELOValid() {
        stats.setELO(1300);
        assertEquals(1300, stats.getELO());
    }

    @Test
    void testSetELONullThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> stats.setELO(null));
    }

    @Test
    void testSetELONegativeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> stats.setELO(-1));
    }

    @Test
    void testSetELOWithoutDbThrowsException() {
        GameStatistics statsNoDb = new GameStatistics(accountID, game, null, profDb);
        assertThrows(IllegalStateException.class, () -> statsNoDb.setELO(1400));
    }

    @Test
    void testSetELOWithoutProfDbThrowsException() {
        GameStatistics statsNoDb = new GameStatistics(accountID, game, testDb, null);
        assertThrows(IllegalStateException.class, () -> statsNoDb.setELO(1400));
    }

}
