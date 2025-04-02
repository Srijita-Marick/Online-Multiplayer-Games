package networking.networking_tests;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import game.tic_tac_toe.TicTacToe;
import match_making.Game;
import match_making.Match;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.*;

import networking.AbstractDatabaseManager;
public class MatchDatabaseManagerTest {
    private final int testPlayerId1 = 111111111;
    private final int testPlayerId2 = 222222222;
    private final int fakePlayerID = 333333333;
    private final String testMatchID1 = "A1C2E3G4I5K6M";
    private final String testMatchID2 = "B1C2E3G4I5K6M";

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        AbstractDatabaseManager.backupAndClearDatabase();
    }
    @AfterAll
    static void tearDownAfterClass() throws Exception {
        AbstractDatabaseManager.restoreDatabaseBackupAndOverrideCurrent();
    }

    @BeforeEach
    void setUp() throws Exception {
        AbstractDatabaseManager.createNewProfile(111111111);
        AbstractDatabaseManager.createNewProfile(222222222);
        //MatchDatabaseManager.matchComplete(testMatchID1,Game.Chess,testPlayerId2,testPlayerId2,"Draw",100,150);
    }
    @AfterEach
    void tearDown() throws Exception {
        AbstractDatabaseManager.clearDatabase();
    }

    @Test
    public void getAndSetELO() {
        MatchDatabaseManager.setPlayerELO(testPlayerId1,Game.Chess,1222);
        MatchDatabaseManager.setPlayerELO(testPlayerId1,Game.ConnectFour,57);
        MatchDatabaseManager.setPlayerELO(testPlayerId1,Game.TicTacToe,1570);

        assertEquals(1222,MatchDatabaseManager.getPlayerELO(testPlayerId1,Game.Chess));
        assertEquals(57,MatchDatabaseManager.getPlayerELO(testPlayerId1,Game.ConnectFour));
        assertEquals(1570,MatchDatabaseManager.getPlayerELO(testPlayerId1,Game.TicTacToe));
    }
    @Test
    public void defaultELOValue(){
        assertEquals(1000, MatchDatabaseManager.getPlayerELO(testPlayerId1, Game.Chess));
        assertEquals(1000, MatchDatabaseManager.getPlayerELO(testPlayerId1, Game.ConnectFour));
        assertEquals(1000, MatchDatabaseManager.getPlayerELO(testPlayerId1, Game.TicTacToe));
    }

    @Test
    public void getAndSetELOWithNoPlayer(){
        assertEquals(-1,MatchDatabaseManager.getPlayerELO(fakePlayerID,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.getPlayerELO(fakePlayerID,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.getPlayerELO(fakePlayerID,Game.TicTacToe));

        assertEquals(-1,MatchDatabaseManager.setPlayerELO(fakePlayerID,Game.Chess,1000));
        assertEquals(-1,MatchDatabaseManager.setPlayerELO(fakePlayerID,Game.ConnectFour,1001));
        assertEquals(-1,MatchDatabaseManager.setPlayerELO(fakePlayerID,Game.TicTacToe,1002));
    }

    @Test
    public void getAndSetGameWins() {
        MatchDatabaseManager.setGameWins(testPlayerId1,12, Game.Chess);
        MatchDatabaseManager.setGameWins(testPlayerId1,5, Game.ConnectFour);
        MatchDatabaseManager.setGameWins(testPlayerId1,15, Game.TicTacToe);

        assertEquals(12,MatchDatabaseManager.getGameWins(testPlayerId1,Game.Chess));
        assertEquals(5,MatchDatabaseManager.getGameWins(testPlayerId1,Game.ConnectFour));
        assertEquals(15,MatchDatabaseManager.getGameWins(testPlayerId1,Game.TicTacToe));
    }
    @Test
    public void defaultGameWinsValue(){
        assertEquals(0, MatchDatabaseManager.getGameWins(testPlayerId1, Game.Chess));
        assertEquals(0, MatchDatabaseManager.getGameWins(testPlayerId1, Game.ConnectFour));
        assertEquals(0, MatchDatabaseManager.getGameWins(testPlayerId1, Game.TicTacToe));
    }

    @Test
    public void getAndSetGameWinsWithNoPlayer(){
        assertEquals(-1,MatchDatabaseManager.getGameWins(fakePlayerID,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.getGameWins(fakePlayerID,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.getGameWins(fakePlayerID,Game.TicTacToe));

        assertEquals(-1,MatchDatabaseManager.setGameWins(fakePlayerID,1,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.setGameWins(fakePlayerID,2,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.setGameWins(fakePlayerID,3,Game.TicTacToe));
    }

    @Test
    public void addGameWinTest(){
        MatchDatabaseManager.setGameWins(testPlayerId1,12, Game.Chess);
        MatchDatabaseManager.setGameWins(testPlayerId1,5, Game.ConnectFour);
        MatchDatabaseManager.setGameWins(testPlayerId1,15, Game.TicTacToe);

        MatchDatabaseManager.addGameWin(testPlayerId1,Game.Chess);
        MatchDatabaseManager.addGameWin(testPlayerId1,Game.ConnectFour);
        MatchDatabaseManager.addGameWin(testPlayerId1,Game.TicTacToe);

        assertEquals(13,MatchDatabaseManager.getGameWins(testPlayerId1,Game.Chess));
        assertEquals(6,MatchDatabaseManager.getGameWins(testPlayerId1,Game.ConnectFour));
        assertEquals(16,MatchDatabaseManager.getGameWins(testPlayerId1,Game.TicTacToe));
    }


    @Test
    public void getAndSetGamesPlayed() {
        MatchDatabaseManager.setGamesPlayed(testPlayerId1,12, Game.Chess);
        MatchDatabaseManager.setGamesPlayed(testPlayerId1,5, Game.ConnectFour);
        MatchDatabaseManager.setGamesPlayed(testPlayerId1,15, Game.TicTacToe);

        assertEquals(12,MatchDatabaseManager.getGamesPlayed(testPlayerId1,Game.Chess));
        assertEquals(5,MatchDatabaseManager.getGamesPlayed(testPlayerId1,Game.ConnectFour));
        assertEquals(15,MatchDatabaseManager.getGamesPlayed(testPlayerId1,Game.TicTacToe));
    }
    @Test
    public void defaultGamesPlayedValue(){
        assertEquals(0, MatchDatabaseManager.getGamesPlayed(testPlayerId1, Game.Chess));
        assertEquals(0, MatchDatabaseManager.getGamesPlayed(testPlayerId1, Game.ConnectFour));
        assertEquals(0, MatchDatabaseManager.getGamesPlayed(testPlayerId1, Game.TicTacToe));
    }

    @Test
    public void getAndSetGamesPlayedWithNoPlayer(){
        assertEquals(-1,MatchDatabaseManager.getGamesPlayed(fakePlayerID,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.getGamesPlayed(fakePlayerID,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.getGamesPlayed(fakePlayerID,Game.TicTacToe));

        assertEquals(-1,MatchDatabaseManager.setGamesPlayed(fakePlayerID,1,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.setGamesPlayed(fakePlayerID,2,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.setGamesPlayed(fakePlayerID,3,Game.TicTacToe));
    }

    @Test
    public void addGamesPlayedTest(){
        MatchDatabaseManager.setGamesPlayed(testPlayerId1,12, Game.Chess);
        MatchDatabaseManager.setGamesPlayed(testPlayerId1,5, Game.ConnectFour);
        MatchDatabaseManager.setGamesPlayed(testPlayerId1,15, Game.TicTacToe);

        MatchDatabaseManager.addGamePlayed(testPlayerId1,Game.Chess);
        MatchDatabaseManager.addGamePlayed(testPlayerId1,Game.ConnectFour);
        MatchDatabaseManager.addGamePlayed(testPlayerId1,Game.TicTacToe);

        assertEquals(13,MatchDatabaseManager.getGamesPlayed(testPlayerId1,Game.Chess));
        assertEquals(6,MatchDatabaseManager.getGamesPlayed(testPlayerId1,Game.ConnectFour));
        assertEquals(16,MatchDatabaseManager.getGamesPlayed(testPlayerId1,Game.TicTacToe));
    }


    @Test
    public void getAndSetTimePlayed() {
        MatchDatabaseManager.setTimePlayed(testPlayerId1,12, Game.Chess);
        MatchDatabaseManager.setTimePlayed(testPlayerId1,5, Game.ConnectFour);
        MatchDatabaseManager.setTimePlayed(testPlayerId1,15, Game.TicTacToe);

        assertEquals(12,MatchDatabaseManager.getTimePlayed(testPlayerId1,Game.Chess));
        assertEquals(5,MatchDatabaseManager.getTimePlayed(testPlayerId1,Game.ConnectFour));
        assertEquals(15,MatchDatabaseManager.getTimePlayed(testPlayerId1,Game.TicTacToe));
    }
    @Test
    public void defaultGamesTimePlayed(){
        assertEquals(0, MatchDatabaseManager.getTimePlayed(testPlayerId1, Game.Chess));
        assertEquals(0, MatchDatabaseManager.getTimePlayed(testPlayerId1, Game.ConnectFour));
        assertEquals(0, MatchDatabaseManager.getTimePlayed(testPlayerId1, Game.TicTacToe));
    }

    @Test
    public void getAndSetTimePlayedWithNoPlayer(){
        assertEquals(-1,MatchDatabaseManager.getTimePlayed(fakePlayerID,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.getTimePlayed(fakePlayerID,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.getTimePlayed(fakePlayerID,Game.TicTacToe));

        assertEquals(-1,MatchDatabaseManager.setTimePlayed(fakePlayerID,1,Game.Chess));
        assertEquals(-1,MatchDatabaseManager.setTimePlayed(fakePlayerID,2,Game.ConnectFour));
        assertEquals(-1,MatchDatabaseManager.setTimePlayed(fakePlayerID,3,Game.TicTacToe));
    }

    @Test
    public void addTimePlayedTest(){
        MatchDatabaseManager.setTimePlayed(testPlayerId1,12, Game.Chess);
        MatchDatabaseManager.setTimePlayed(testPlayerId1,5, Game.ConnectFour);
        MatchDatabaseManager.setTimePlayed(testPlayerId1,15, Game.TicTacToe);

        MatchDatabaseManager.addTimePlayed(testPlayerId1,Game.Chess,1);
        MatchDatabaseManager.addTimePlayed(testPlayerId1,Game.ConnectFour,1);
        MatchDatabaseManager.addTimePlayed(testPlayerId1,Game.TicTacToe,1);

        assertEquals(13,MatchDatabaseManager.getTimePlayed(testPlayerId1,Game.Chess));
        assertEquals(6,MatchDatabaseManager.getTimePlayed(testPlayerId1,Game.ConnectFour));
        assertEquals(16,MatchDatabaseManager.getTimePlayed(testPlayerId1,Game.TicTacToe));
    }


    @Test
    public void getAndSetPlayerMatchHistory() {
        MatchDatabaseManager.setPlayerMatchHistory(testPlayerId1,new String[]{"A2f9pUGm417Qt"} , Game.Chess);
        MatchDatabaseManager.setPlayerMatchHistory(testPlayerId1,new String[]{"A27G98H7Jp091","PiCnwU92N70M6"}, Game.ConnectFour);
        MatchDatabaseManager.setPlayerMatchHistory(testPlayerId1,new String[]{"EFot94820Pl0r"} , Game.TicTacToe);

        assertEquals("A2f9pUGm417Qt", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.Chess)[0]);
        assertEquals("A27G98H7Jp091", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.ConnectFour)[0]);
        assertEquals("PiCnwU92N70M6", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.ConnectFour)[1]);
        assertEquals("EFot94820Pl0r", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.TicTacToe)[0]);

    }

    @Test
    public void addToMatchHistory() {
        MatchDatabaseManager.setPlayerMatchHistory(testPlayerId1,new String[]{"A2f9pUGm417Qt"} , Game.Chess);
        MatchDatabaseManager.setPlayerMatchHistory(testPlayerId1,new String[]{"A27G98H7Jp091"}, Game.ConnectFour);
        MatchDatabaseManager.setPlayerMatchHistory(testPlayerId1,new String[]{"EFot94820Pl0r"} , Game.TicTacToe);

        MatchDatabaseManager.addMatchToPlayerMatchHistory(testPlayerId1,"QQQQQQQQQQQQQ",Game.Chess);
        MatchDatabaseManager.addMatchToPlayerMatchHistory(testPlayerId1,"PPPPPPPPPPPPP",Game.ConnectFour);
        MatchDatabaseManager.addMatchToPlayerMatchHistory(testPlayerId1,"LLLLLLLLLLLLL",Game.TicTacToe);

        assertEquals("QQQQQQQQQQQQQ", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.Chess)[1]);
        assertEquals("PPPPPPPPPPPPP", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.ConnectFour)[1]);
        assertEquals("LLLLLLLLLLLLL", MatchDatabaseManager.getPlayerMatchHistory(testPlayerId1, Game.TicTacToe)[1]);
    }

    /*

    TESTS FOR MATCH HISTORY FUNCTIONS

     */

    @Test
    public void matchCompleteTest() {
        MatchDatabaseManager.matchComplete(testMatchID1,Game.Chess,testPlayerId1,testPlayerId2,"Winner",testPlayerId1,100,150);
        assertEquals(Game.Chess, MatchDatabaseManager.getMatchGameType(testMatchID1));
        assertEquals(testPlayerId1, MatchDatabaseManager.getPlayersOfMatch(testMatchID1)[0]);
        assertEquals(testPlayerId2, MatchDatabaseManager.getPlayersOfMatch(testMatchID1)[1]);
        assertEquals("Winner", MatchDatabaseManager.getOutcomeOfMatch(testMatchID1));
        assertEquals(testPlayerId1, MatchDatabaseManager.getWinningPlayerOfMatch(testMatchID1));
        assertEquals(100,MatchDatabaseManager.getTotalMovesOfMatch(testMatchID1));
        assertEquals(150,MatchDatabaseManager.getMatchTime(testMatchID1));
    }

    @Test
    public void matchCompleteTestDraw(){
        MatchDatabaseManager.matchComplete(testMatchID1,Game.Chess,testPlayerId1,testPlayerId2,"Draw",100,150);
        assertEquals(Game.Chess, MatchDatabaseManager.getMatchGameType(testMatchID1));
        assertEquals(testPlayerId1, MatchDatabaseManager.getPlayersOfMatch(testMatchID1)[0]);
        assertEquals(testPlayerId2, MatchDatabaseManager.getPlayersOfMatch(testMatchID1)[1]);
        assertEquals("Draw", MatchDatabaseManager.getOutcomeOfMatch(testMatchID1));
        assertEquals(-1, MatchDatabaseManager.getWinningPlayerOfMatch(testMatchID1));
        assertEquals(100,MatchDatabaseManager.getTotalMovesOfMatch(testMatchID1));
        assertEquals(150,MatchDatabaseManager.getMatchTime(testMatchID1));
    }

    @Test
    public void getAndSetMatchType(){
        MatchDatabaseManager.setMatchGameType("QQQQQQQQQQQQQ", Game.Chess);
        MatchDatabaseManager.setMatchGameType("PPPPPPPPPPPPP", Game.ConnectFour);
        MatchDatabaseManager.setMatchGameType("LLLLLLLLLLLLL", Game.TicTacToe);

        assertEquals("Chess", MatchDatabaseManager.getMatchGameType("QQQQQQQQQQQQQ"));
        assertEquals("ConnectFour", MatchDatabaseManager.getMatchGameType("PPPPPPPPPPPPP"));
        assertEquals("TicTacToe", MatchDatabaseManager.getMatchGameType("LLLLLLLLLLLLL"));
    }

    @Test
    public void defaultMatchType() throws Exception {
        assertEquals(null, MatchDatabaseManager.getMatchGameType("QQQQQQQQQQQQQ"));
    }

    @Test
    public void setMatchTypeWithNoMatch() {
        assertEquals(-1,MatchDatabaseManager.setMatchGameType("QQQQQQQQQQQQQ", Game.Chess));
    }

    @Test
    public void getAndSetPlayersOfMatch(){
        MatchDatabaseManager.setPlayersOfMatch("A2f9pUGm417Qt", testPlayerId2, testPlayerId2);

        assertEquals(testPlayerId1, MatchDatabaseManager.getPlayersOfMatch("A2f9pUGm417Qt")[0]);
        assertEquals(testPlayerId2, MatchDatabaseManager.getPlayersOfMatch("A2f9pUGm417Qt")[1]);

    }

    @Test
    public void defaultPlayersOfMatch() throws Exception {
        assertEquals(0, MatchDatabaseManager.getPlayersOfMatch("QQQQQQQQQQQQQ").length);
    }

    @Test
    public void setPlayersWithNoMatch() {
        assertEquals(-1,MatchDatabaseManager.setPlayersOfMatch("A2f9pUGm417Qt", testPlayerId2, testPlayerId2));
    }

    @Test
    public void getAndSetOutcomeOfMatch(){
        MatchDatabaseManager.setOutcomeOfMatch("A2f9pUGm417Qt", "Draw");
        MatchDatabaseManager.setOutcomeOfMatch("A2f9pUGm417Qe", "Winner");

        assertEquals("Draw", MatchDatabaseManager.getOutcomeOfMatch("A2f9pUGm417Qt"));
        assertEquals("Winner", MatchDatabaseManager.getOutcomeOfMatch("A2f9pUGm417Qe"));
    }

    @Test
    public void defaultOutcomeOfMatch() throws Exception {
        assertEquals(null, MatchDatabaseManager.getOutcomeOfMatch("A2f9pUGm417Qt"));
    }

    @Test
    public void setOutcomeWithNoMatch() {
        assertEquals(-1,MatchDatabaseManager.setOutcomeOfMatch("A2f9pUGm417Qt", "Draw"));
    }

    @Test
    public void getAndSetWinner(){
        MatchDatabaseManager.setWinningPlayerOfMatch("A2f9pUGm417Qt", testPlayerId2);

        assertEquals(testPlayerId2, MatchDatabaseManager.getWinningPlayerOfMatch("A2f9pUGm417Qt"));
    }

    @Test
    public void defaultWinner() throws Exception {
        assertEquals(-1, MatchDatabaseManager.getWinningPlayerOfMatch("A2f9pUGm417Qt"));
    }

    @Test
    public void setWinnerWithNoMatch() {
        assertEquals(-1,MatchDatabaseManager.setWinningPlayerOfMatch("A2f9pUGm417Qt", testPlayerId2));
    }

    @Test
    public void getAndSetTotalMoves(){
        MatchDatabaseManager.setTotalMovesOfMatch("A2f9pUGm417Qt", 4);

        assertEquals(4, MatchDatabaseManager.getTotalMovesOfMatch("A2f9pUGm417Qt"));
    }

    @Test
    public void defaultTotalMoves() throws Exception {
        assertEquals(-1, MatchDatabaseManager.getTotalMovesOfMatch("A2f9pUGm417Qt"));
    }

    @Test
    public void setMovesWithNoMatch() {
        assertEquals(-1,MatchDatabaseManager.setTotalMovesOfMatch("A2f9pUGm417Qt", 4));
    }

    @Test
    public void getAndSetMatchTime(){
        MatchDatabaseManager.setMatchTime("A2f9pUGm417Qt", 20);

        assertEquals(4, MatchDatabaseManager.getMatchTime("A2f9pUGm417Qt"));
    }

    @Test
    public void defaultMatchTime() throws Exception {
        assertEquals(-1, MatchDatabaseManager.getMatchTime("A2f9pUGm417Qt"));
    }

    @Test
    public void setTimeWithNoMatch() {
        assertEquals(-1,MatchDatabaseManager.setMatchTime("A2f9pUGm417Qt", 20));
    }



}
