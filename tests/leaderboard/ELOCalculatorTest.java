package leaderboard;

import match_making.Game;

import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ELOCalculatorTest {
    private ELOCalculator eloCalculator;
    private GameStatistics player1;
    private GameStatistics player2;
    private MatchInfo matchInfo;

    /**
     * Set up the test variables for ELOCalculator class
     */
    @BeforeEach
    void setUp() {
        // initialize ELOCalculator
        eloCalculator = new ELOCalculator(Game.Chess);

        // initialize database managers
        MatchDatabaseManager matchDB = new MatchDatabaseManager();
        ProfileDatabaseManager profileDB = new ProfileDatabaseManager();

        // create GameStats
        player1 = new GameStatistics(1, Game.Chess, matchDB, profileDB);
        player2 = new GameStatistics(2, Game.Chess, matchDB, profileDB);

        player1.setELO(1200);
        player2.setELO(1400);

        // initialize MatchInfo
        matchInfo = new MatchInfo(1001, Game.Chess);
    }

    @Test
    void testUpdateScores_Player1Wins() {
        matchInfo.setWinnerID(player1.getAccountID());  // Player 1 wins
        eloCalculator.updateScores(player1, player2, matchInfo);

        assertTrue(player1.getELO() > 1200, "Player 1's ELO should increase");
        assertTrue(player2.getELO() < 1400, "Player 2's ELO should decrease");
    }

    @Test
    void testUpdateScores_Player2Wins() {
        matchInfo.setWinnerID(player2.getAccountID());  // Player 2 wins
        eloCalculator.updateScores(player1, player2, matchInfo);

        assertTrue(player1.getELO() < 1200, "Player 1's ELO should decrease");
        assertTrue(player2.getELO() > 1400, "Player 2's ELO should increase");
    }

    @Test
    void testNullPlayerStats() {
        assertThrows(NullPointerException.class, () -> {
            eloCalculator.updateScores(null, player2, matchInfo);
        }, "Null player1 should throw NullPointerException");

        assertThrows(NullPointerException.class, () -> {
            eloCalculator.updateScores(player1, null, matchInfo);
        }, "Null player2 should throw NullPointerException");
    }

    @Test
    void testNullMatchInfo() {
        assertThrows(NullPointerException.class, () -> {
            eloCalculator.updateScores(player1, player2, null);
        }, "Null MatchInfo should throw NullPointerException");
    }
}
