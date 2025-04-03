package match_making;

import game.GameServerController;
import game.chess.ChessServerController;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import networking.QueueDatabaseManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatchMakerTest {
    private MatchDatabaseManager matchDB;
    private QueueDatabaseManager queueDB;
    private ProfileDatabaseManager profileDB;
    private MatchMaker matchMaker;

    @BeforeEach
    void setUp() {
        matchDB = new MatchDatabaseManager();
        queueDB = new QueueDatabaseManager();
        profileDB = new ProfileDatabaseManager();
        matchMaker = new MatchMaker(matchDB, queueDB, profileDB);
    }

    @Test
    void testFindMatch_NoPlayersInQueue_ReturnsNull() {
        int playerID = 1;
        Game game = Game.Chess;

        GameServerController result = matchMaker.findMatch(playerID, game);

        assertNull(result, "Expected null when no players are in queue");
    }

    @Test
    void testFindMatch_FindsOpponent_ReturnsGameServerController() {
        int player1ID = 1;
        int opponentID = 2;
        Game game = Game.Chess;

        queueDB.addPlayerToQueue(opponentID, game);

        GameServerController result = matchMaker.findMatch(player1ID, game);

        assertNotNull(result, "Expected a GameServerController instance");
    }

    @Test
    void testLeaveQueue_RemovesPlayerFromQueue() {
        int playerID = 1;
        Game game = Game.Chess;

        matchMaker.leaveQueue(playerID, game);

        assertFalse(queueDB.getAllPlayersInQueue(game).length > 0, "Player should be removed from queue");
    }

    @Test
    void testHostAndUnhostMatch() {
        int playerID = 1;
        Game game = Game.Chess;

        matchMaker.hostMatch(playerID, game);
        assertTrue(matchMaker.getHosts(game).contains(playerID), "Player should be in hosts list");

        matchMaker.unhostMatch(playerID, game);
        assertFalse(matchMaker.getHosts(game).contains(playerID), "Player should be removed from hosts list");
    }
}
