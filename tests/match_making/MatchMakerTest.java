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
        //Setting test ID for test
        this.validID1 = 1;
        this.validID2 = 2;
        this.validID3 = 3;
        this.validID4 = 4;

        //Setting invalid ID for test
        this.invalidID = 5;

        //Backup database
        AbstractDatabaseManager.backupDatabase();

        //Create test user
        AbstractDatabaseManager.createNewProfile(validID1);
        AbstractDatabaseManager.createNewProfile(validID2);
        AbstractDatabaseManager.createNewProfile(validID3);
        AbstractDatabaseManager.createNewProfile(validID4);

        //Basic constructor
        this.matchDb = new MatchDatabaseManager(){
            @Override
            public int getPlayerELO(int playerID, Game game) {
                if (game == Game.Chess){
                    if (playerID == validID1)
                        return 351;
                    else if (playerID == validID2)
                        return 1647;
                    else if (playerID == validID3)
                        return 1378;
                    else if (playerID == validID4)
                        return 923;
                } else if (game == Game.TicTacToe){
                    if (playerID == validID1)
                        return 1904;
                    else if (playerID == validID2)
                        return 198;
                    else if (playerID == validID3)
                        return 1262;
                    else if (playerID == validID4)
                        return 671;
                } else if (game == Game.ConnectFour){
                    if (playerID == validID1)
                        return 1090;
                    else if (playerID == validID2)
                        return 921;
                    else if (playerID == validID3)
                        return 1359;
                    else if (playerID == validID4)
                        return 364;
                }
                return 0;
            }
        };
        this.queueDb = new QueueDatabaseManager(){
            @Override
            public int addPlayerToQueue(int playerID,Game game){
                return 1;
            }

            @Override
            public int[] getAllPlayersInQueue(Game game){
                return switch (game){
                    case Chess,TicTacToe,ConnectFour -> new int[]{validID1,validID2,validID3,validID4};
                };
            }

            @Override
            public int getPlayerMatchmakingAttempts(int playerID, Game game) {
                return 10;
            }

            @Override
            public void removePlayerFromQueue(int playerID, Game game){}

            @Override
            public int setPlayerMatchmakingAttempts(int playerID,Game game,int attempts){return 0;}

        };
        this.profileDb = new ProfileDatabaseManager(){
            @Override
            public String getPlayerUsername(int playerID){
                return switch (playerID){
                    case 1 -> "1";
                    case 2 -> "2";
                    case 3 -> "3";
                    case 4 -> "4";
                    default -> null;
                };
            }
        };

        matchMaker = new MatchMaker(matchDb, queueDb, profileDb);


    }
    @AfterEach
    void setDown(){
        AbstractDatabaseManager.restoreDatabaseBackupAndOverrideCurrent();
    }

    @Test
    void findMatchTest_InvalidID_ExpectInvalidPlayerIDException(){
        Assertions.assertThrows(InvalidPlayerIDException.class , () -> {
            matchMaker.findMatch(invalidID,Game.Chess);
        }, "Expected InvalidPlayerIDException");
    }

    @Test
    void findMatchTest_EmptyQueue_ExpectNullReturns(){
        queueDb = new QueueDatabaseManager(){
            @Override
            public int addPlayerToQueue(int playerID,Game game){
                return 1;
            }

            @Override
            public int[] getAllPlayersInQueue(Game game){
                return switch (game){
                    case Chess,TicTacToe,ConnectFour -> new int[]{};
                };
            }

            @Override
            public int getPlayerMatchmakingAttempts(int playerID, Game game) {
                return 10;
            }

            @Override
            public void removePlayerFromQueue(int playerID, Game game){}

            @Override
            public int setPlayerMatchmakingAttempts(int playerID,Game game,int attempts){return 0;}

        };
        matchMaker = new MatchMaker(this.matchDb,queueDb,this.profileDb);

        assertNull(matchMaker.findMatch(validID1,Game.Chess));
        assertNull(matchMaker.findMatch(validID1,Game.TicTacToe));
        assertNull(matchMaker.findMatch(validID1,Game.ConnectFour));
    }

    @Test
    void findMatchTest_NoSuitableOpponent_ExpectNullReturns(){
        queueDb = new QueueDatabaseManager(){
            @Override
            public int addPlayerToQueue(int playerID,Game game){
                return 1;
            }

            @Override
            public int[] getAllPlayersInQueue(Game game){
                return switch (game){
                    case Chess,TicTacToe,ConnectFour -> new int[]{validID1,validID2,validID3,validID4};
                };
            }

            @Override
            public int getPlayerMatchmakingAttempts(int playerID, Game game) {
                return 0;
            }

            @Override
            public void removePlayerFromQueue(int playerID, Game game){}

            @Override
            public int setPlayerMatchmakingAttempts(int playerID,Game game,int attempts){return 0;}

        };
        matchMaker = new MatchMaker(this.matchDb,queueDb,this.profileDb);

        assertNull(matchMaker.findMatch(validID1,Game.Chess));
        assertNull(matchMaker.findMatch(validID1,Game.TicTacToe));
        assertNull(matchMaker.findMatch(validID1,Game.ConnectFour));
    }


    @Test
    void findMatchTest_SuitableOpponentAvailable_ExpectNotNullReturns(){
        //Currently we cannot create GameServerController for Tictactoe and connect four
        assertNotNull(matchMaker.findMatch(validID1,Game.Chess));
        assertNotNull(matchMaker.findMatch(validID1,Game.TicTacToe));
        assertNotNull(matchMaker.findMatch(validID1,Game.ConnectFour));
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
        ArrayList<String> testList = new ArrayList<>();
        testList.add(Integer.toString(validID1));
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

    @Test
    void joinMatchTest_NoMatchExist_ExpectsMatchNotFoundException(){
        assertThrows(MatchNotFoundException.class, () ->{
            matchMaker.joinMatch(validID1,validID2,Game.Chess);
        });
    }

    @Test
    void joinMatchTest_MatchExist_ExpectsNotNull(){
        matchMaker.hostMatch(validID2,Game.Chess);
        assertNotNull(matchMaker.joinMatch(validID1,validID2,Game.Chess));
    }
}
