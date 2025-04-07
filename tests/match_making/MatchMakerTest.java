package match_making;

import networking.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MatchMakerTest {
    private MatchDatabaseManager matchDb;
    private QueueDatabaseManager queueDb;
    private ProfileDatabaseManager profileDb;
    private MatchMaker matchMaker;
    private int validID1, validID2, validID3, validID4;
    private int invalidID;

    @BeforeEach
    void setUp() {
        //Basic constructor
        matchDb = new MatchDatabaseManager();
        queueDb = new QueueDatabaseManager();
        profileDb = new ProfileDatabaseManager();
        matchMaker = new MatchMaker(matchDb, queueDb, profileDb);

        //Setting test ID for test
        validID1 = 88644260;
        validID2 = 60045632;
        validID3 = 65107056;
        validID4 = 18992066;

        //Setting invalid ID for test
        invalidID = 55723383;

        //Back up database
        AbstractDatabaseManager.backupDatabase();

        //Create test user in database
        AbstractDatabaseManager.createNewProfile(validID1);
        AbstractDatabaseManager.createNewProfile(validID2);
        AbstractDatabaseManager.createNewProfile(validID3);
        AbstractDatabaseManager.createNewProfile(validID4);

        // Set necessary user info
        profileDb.setPlayerUsername(validID1, "1");
        profileDb.setPlayerUsername(validID2, "2");
        profileDb.setPlayerUsername(validID3, "3");
        profileDb.setPlayerUsername(validID4, "4");

        //Set ELO for test in database
        matchDb.setPlayerELO(validID1, Game.Chess, 351);
        matchDb.setPlayerELO(validID1, Game.TicTacToe, 1904);
        matchDb.setPlayerELO(validID1, Game.ConnectFour, 1090);

        matchDb.setPlayerELO(validID2, Game.Chess, 1647);
        matchDb.setPlayerELO(validID2, Game.TicTacToe, 198);
        matchDb.setPlayerELO(validID2, Game.ConnectFour, 921);

        matchDb.setPlayerELO(validID3, Game.Chess, 1378);
        matchDb.setPlayerELO(validID3, Game.TicTacToe, 1262);
        matchDb.setPlayerELO(validID3, Game.ConnectFour, 1359);

        matchDb.setPlayerELO(validID4, Game.Chess, 923);
        matchDb.setPlayerELO(validID4, Game.TicTacToe, 671);
        matchDb.setPlayerELO(validID4, Game.ConnectFour, 364);

        queueDb.addPlayerToQueue(validID1,Game.Chess);
        queueDb.addPlayerToQueue(validID1,Game.TicTacToe);
        queueDb.addPlayerToQueue(validID1,Game.ConnectFour);

        queueDb.addPlayerToQueue(validID2,Game.Chess);
        queueDb.addPlayerToQueue(validID2,Game.TicTacToe);
        queueDb.addPlayerToQueue(validID2,Game.ConnectFour);

        queueDb.addPlayerToQueue(validID3,Game.Chess);
        queueDb.addPlayerToQueue(validID3,Game.TicTacToe);
        queueDb.addPlayerToQueue(validID3,Game.ConnectFour);

        queueDb.addPlayerToQueue(validID4,Game.Chess);
        queueDb.addPlayerToQueue(validID4,Game.TicTacToe);
        queueDb.addPlayerToQueue(validID4,Game.ConnectFour);
    }

    @AfterEach
    void setDown() {
        AbstractDatabaseManager.restoreDatabaseBackupAndOverrideCurrent();
        queueDb.clearQueue(Game.Chess);
        queueDb.clearQueue(Game.TicTacToe);
        queueDb.clearQueue(Game.ConnectFour);
    }

    @Test
    void findMatchTest_InvalidID_ExpectInvalidPlayerIDException(){
        Assertions.assertThrows(InvalidPlayerIDException.class , () -> {
            matchMaker.findMatch(invalidID,Game.Chess);
        }, "Expected InvalidPlayerIDException");
    }

    @Test
    void findMatchTest_EmptyQueue_ExpectNullReturns(){
        queueDb.clearQueue(Game.Chess);
        queueDb.clearQueue(Game.TicTacToe);
        queueDb.clearQueue(Game.ConnectFour);

        assertNull(matchMaker.findMatch(validID1,Game.Chess));
        assertNull(matchMaker.findMatch(validID1,Game.TicTacToe));
        assertNull(matchMaker.findMatch(validID1,Game.ConnectFour));
    }

    @Test
    void findMatchTest_NoSuitableOpponent_ExpectNullReturns(){
        assertNull(matchMaker.findMatch(validID1,Game.Chess));
        assertNull(matchMaker.findMatch(validID1,Game.TicTacToe));
        assertNull(matchMaker.findMatch(validID1,Game.ConnectFour));
    }

    @Test
    void findMatchTest_SuitableOpponentAvailable_ExpectNotNullReturns(){
        matchDb.setPlayerELO(validID2, Game.Chess, 351);
        matchDb.setPlayerELO(validID2, Game.TicTacToe, 1904);
        matchDb.setPlayerELO(validID2, Game.ConnectFour, 1090);

        //Currently we cannot create GameServerController for Tictactoe and connect four
        assertNotNull(matchMaker.findMatch(validID1,Game.Chess));
        assertNotNull(matchMaker.findMatch(validID1,Game.TicTacToe));
        //assertNotNull(MATCHMAKER.findMatch(VALIDID1,Game.ConnectFour));
    }

    @Test
    void hostMatchTest_AddingAnUnknownPlayerToHost_ExpectsInvalidPlayerIDException(){
        assertThrows(InvalidPlayerIDException.class, () -> {
            matchMaker.hostMatch(invalidID,Game.Chess);
        });
        assertThrows(InvalidPlayerIDException.class, () -> {
            matchMaker.hostMatch(invalidID,Game.TicTacToe);
        });
        assertThrows(InvalidPlayerIDException.class, () -> {
            matchMaker.hostMatch(invalidID,Game.ConnectFour);
        });
    }

    @Test
    void hostMatchTest_AddingAPlayerToHost(){
        List<String> testList = new ArrayList<>();
        testList.add("1");
        matchMaker.hostMatch(validID1,Game.Chess);

        assertEquals(testList, matchMaker.getHosts(Game.Chess));
    }

    @Test
    void unhostMatchTest_RemovingAnUnknownPlayerToHost_ExpectsInvalidPlayerIDException(){
        assertThrows(InvalidPlayerIDException.class, () -> {
           matchMaker.unhostMatch(invalidID,Game.Chess);
        });
    }

    @Test
    void unhostMatchTest_RemovingAPlayerNotInHost_ExpectsUnknownMatchException(){
        assertThrows(UnknownMatchException.class, () -> {
           matchMaker.unhostMatch(validID1,Game.Chess);
        });
    }

}
