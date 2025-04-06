package leaderboard;

import match_making.Game;
import match_making.InvalidPlayerIDException;
import match_making.MatchMaker;
import match_making.UnknownMatchException;
import networking.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatchMakerTest {
    private MatchDatabaseManager MATCHDB;
    private QueueDatabaseManager QUEUEDB;
    private ProfileDatabaseManager PROFILEDB;
    private MatchMaker MATCHMAKER;
    private int VALIDID1, VALIDID2, VALIDID3, VALIDID4;
    private int INVALIDID;
    private Game CHESS, CONNECTFOUR, TICTACTOE;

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
        INVALIDID = 55723383;

        //Setting Games Enum
        CHESS = Game.Chess;
        TICTACTOE = Game.TicTacToe;
        CONNECTFOUR = Game.ConnectFour;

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

        QUEUEDB.addPlayerToQueue(VALIDID1,CHESS);
        QUEUEDB.addPlayerToQueue(VALIDID1,TICTACTOE);
        QUEUEDB.addPlayerToQueue(VALIDID1,CONNECTFOUR);

        QUEUEDB.addPlayerToQueue(VALIDID2,CHESS);
        QUEUEDB.addPlayerToQueue(VALIDID2,TICTACTOE);
        QUEUEDB.addPlayerToQueue(VALIDID2,CONNECTFOUR);

        QUEUEDB.addPlayerToQueue(VALIDID3,CHESS);
        QUEUEDB.addPlayerToQueue(VALIDID3,TICTACTOE);
        QUEUEDB.addPlayerToQueue(VALIDID3,CONNECTFOUR);

        QUEUEDB.addPlayerToQueue(VALIDID4,CHESS);
        QUEUEDB.addPlayerToQueue(VALIDID4,TICTACTOE);
        QUEUEDB.addPlayerToQueue(VALIDID4,CONNECTFOUR);
    }

    @AfterEach
    void setDown() {
        AbstractDatabaseManager.restoreDatabaseBackupAndOverrideCurrent();
        QUEUEDB.clearQueue(CHESS);
        QUEUEDB.clearQueue(TICTACTOE);
        QUEUEDB.clearQueue(CONNECTFOUR);
    }

    @Test
    void findMatchTest_InvalidID_ExpectInvalidPlayerIDException(){
        Assertions.assertThrows(InvalidPlayerIDException.class , () -> {
            MATCHMAKER.findMatch(INVALIDID,CHESS);
        }, "Expected InvalidPlayerIDException");
    }

    @Test
    void findMatchTest_EmptyQueue_ExpectNullReturns(){
        QUEUEDB.clearQueue(CHESS);
        QUEUEDB.clearQueue(TICTACTOE);
        QUEUEDB.clearQueue(CONNECTFOUR);

        assertNull(MATCHMAKER.findMatch(VALIDID1,CHESS));
        assertNull(MATCHMAKER.findMatch(VALIDID1,TICTACTOE));
        assertNull(MATCHMAKER.findMatch(VALIDID1,CONNECTFOUR));
    }

    @Test
    void findMatchTest_NoSuitableOpponent_ExpectNullReturns(){
        assertNull(MATCHMAKER.findMatch(VALIDID1,CHESS));
        assertNull(MATCHMAKER.findMatch(VALIDID1,TICTACTOE));
        assertNull(MATCHMAKER.findMatch(VALIDID1,CONNECTFOUR));
    }

    @Test
    void findMatchTest_SuitableOpponentAvailable_ExpectNotNullReturns(){
        MATCHDB.setPlayerELO(VALIDID2, CHESS, 351);
        MATCHDB.setPlayerELO(VALIDID2, TICTACTOE, 1904);
        MATCHDB.setPlayerELO(VALIDID2, CONNECTFOUR, 1090);

        //Currently we cannot create GameServerController for Tictactoe and connect four
        assertNotNull(MATCHMAKER.findMatch(VALIDID1,CHESS));
        assertNotNull(MATCHMAKER.findMatch(VALIDID1,TICTACTOE));
        //assertNotNull(MATCHMAKER.findMatch(VALIDID1,CONNECTFOUR));
    }

    @Test
    void hostMatchTest_AddingAnUnknownPlayerToHost_ExpectsInvalidPlayerIDException(){
        assertThrows(InvalidPlayerIDException.class, () -> {
            MATCHMAKER.hostMatch(INVALIDID,CHESS);
        });
        assertThrows(InvalidPlayerIDException.class, () -> {
            MATCHMAKER.hostMatch(INVALIDID,TICTACTOE);
        });
        assertThrows(InvalidPlayerIDException.class, () -> {
            MATCHMAKER.hostMatch(INVALIDID,CONNECTFOUR);
        });
    }

    @Test
    void hostMatchTest_AddingAPlayerToHost(){
        List<Integer> testList = new ArrayList<>();
        testList.add(VALIDID1);
        MATCHMAKER.hostMatch(VALIDID1,CHESS);

        assertEquals(testList,MATCHMAKER.getHosts(CHESS));
    }

    @Test
    void unhostMatchTest_RemovingAnUnknownPlayerToHost_ExpectsInvalidPlayerIDException(){
        assertThrows(InvalidPlayerIDException.class, () -> {
           MATCHMAKER.unhostMatch(INVALIDID,CHESS);
        });
    }

    @Test
    void unhostMatchTest_RemovingAPlayerNotInHost_ExpectsUnknownMatchException(){
        assertThrows(UnknownMatchException.class, () -> {
           MATCHMAKER.unhostMatch(VALIDID1,CHESS);
        });
    }

}
