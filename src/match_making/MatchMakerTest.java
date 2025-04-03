package match_making;

import game.GameServerController;
import networking.AbstractDatabaseManager;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import networking.QueueDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatchMakerTest {
    private MatchDatabaseManager MATCHDB;
    private QueueDatabaseManager QUEUEDB;
    private ProfileDatabaseManager PROFILEDB;
    private MatchMaker MATCHMAKER;
    private int VALIDID1,VALIDID2,VALIDID3,VALIDID4;
    private int INVALIDID1,INVALIDID2,INVALIDID3,INVALIDID4;

    @BeforeEach
    void setUp() {
        //Basic constructor
        MATCHDB = new MatchDatabaseManager();
        QUEUEDB = new QueueDatabaseManager();
        PROFILEDB = new ProfileDatabaseManager();
        MATCHMAKER = new MatchMaker(MATCHDB, QUEUEDB, PROFILEDB);

        //Setting test ID for test
        VALIDID1 = 88644260;
        VALIDID2 = 60045632;
        VALIDID3 = 65107056;
        VALIDID4 = 18992066;

        //Setting invalid ID for test
        INVALIDID1 = 55723383;
        INVALIDID2 = 59839192;
        INVALIDID3 = 97002408;
        INVALIDID4 = 20854392;

        //Back up database
        AbstractDatabaseManager.backupDatabase();

        //Create test user in database
        AbstractDatabaseManager.createNewProfile(VALIDID1);
        AbstractDatabaseManager.createNewProfile(VALIDID2);
        AbstractDatabaseManager.createNewProfile(VALIDID3);
        AbstractDatabaseManager.createNewProfile(VALIDID4);

        //Set ELO for test in database
        MATCHDB.setPlayerELO(VALIDID1, CHESS, 351);
        MATCHDB.setPlayerELO(VALIDID1, TICTACTOE, 1904);
        MATCHDB.setPlayerELO(VALIDID1, CONNECTFOUR, 1090);

        MATCHDB.setPlayerELO(VALIDID2, CHESS, 1647);
        MATCHDB.setPlayerELO(VALIDID2, TICTACTOE, 198);
        MATCHDB.setPlayerELO(VALIDID2, CONNECTFOUR, 921);

        MATCHDB.setPlayerELO(VALIDID3, CHESS, 1378);
        MATCHDB.setPlayerELO(VALIDID3, TICTACTOE, 1262);
        MATCHDB.setPlayerELO(VALIDID3, CONNECTFOUR, 1359);

        MATCHDB.setPlayerELO(VALIDID4, CHESS, 923);
        MATCHDB.setPlayerELO(VALIDID4, TICTACTOE, 671);
        MATCHDB.setPlayerELO(VALIDID4, CONNECTFOUR, 364);
    }

    @AfterEach
    void setDown(){
        AbstractDatabaseManager.restoreDatabaseBackupAndOverrideCurrent();
    }

    @Test
    void testFindMatch_InvalidPlayerID_ThrowsInvalidPlayerIDException(){
        
    }

    @Test
    void testFindMatch_NoPlayersInQueue_ReturnsNull() {
        int playerID = 1;
        Game game = Game.Chess;

        GameServerController result = MATCHMAKER.findMatch(playerID, game);

        assertNull(result, "Expected null when no players are in queue");
    }

    @Test
    void testFindMatch_FindsOpponent_ReturnsGameServerController() {
        int player1ID = 1;
        int opponentID = 2;
        Game game = Game.Chess;

        QUEUEDB.addPlayerToQueue(opponentID, game);

        GameServerController result = MATCHMAKER.findMatch(player1ID, game);

        assertNotNull(result, "Expected a GameServerController instance");
    }

    @Test
    void testLeaveQueue_RemovesPlayerFromQueue() {
        int playerID = 1;
        Game game = Game.Chess;

        MATCHMAKER.leaveQueue(playerID, game);

        assertFalse(QUEUEDB.getAllPlayersInQueue(game).length > 0, "Player should be removed from queue");
    }

    @Test
    void testHostAndUnhostMatch() {
        int playerID = 1;
        Game game = Game.Chess;

        MATCHMAKER.hostMatch(playerID, game);
        assertTrue(MATCHMAKER.getHosts(game).contains(playerID), "Player should be in hosts list");

        MATCHMAKER.unhostMatch(playerID, game);
        assertFalse(MATCHMAKER.getHosts(game).contains(playerID), "Player should be removed from hosts list");
    }
}
