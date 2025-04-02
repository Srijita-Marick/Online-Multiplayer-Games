package networking.networking_tests;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;

import match_making.Game;
import networking.QueueDatabaseManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.*;

import java.util.Queue;

public class QueueDatabaseManagerTest {
    private final int testPlayerId1 = 111111111;
    private final int testPlayerId2 = 222222222;
    private final int fakePlayerID = 333333333;

    @BeforeAll
    public static void setUpClass() throws Exception {
        QueueDatabaseManager.clearQueue(Game.Chess);
        QueueDatabaseManager.clearQueue(Game.ConnectFour);
        QueueDatabaseManager.clearQueue(Game.TicTacToe);

        QueueDatabaseManager.clearAllHostIDs(Game.Chess);
        QueueDatabaseManager.clearAllHostIDs(Game.ConnectFour);
        QueueDatabaseManager.clearAllHostIDs(Game.TicTacToe);
    }

    @AfterEach
    void setUpBeforeClass() throws Exception {
        QueueDatabaseManager.clearQueue(Game.Chess);
        QueueDatabaseManager.clearQueue(Game.ConnectFour);
        QueueDatabaseManager.clearQueue(Game.TicTacToe);

        QueueDatabaseManager.clearAllHostIDs(Game.Chess);
        QueueDatabaseManager.clearAllHostIDs(Game.ConnectFour);
        QueueDatabaseManager.clearAllHostIDs(Game.TicTacToe);
    }

    @Test
    public void getAndAddAllPlayersInQueue(){
        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.Chess);
        QueueDatabaseManager.addPlayerToQueue(testPlayerId2, Game.Chess);
        int[] chessQueue = QueueDatabaseManager.getAllPlayersInQueue(Game.Chess);
        assertEquals(testPlayerId1, chessQueue[0]);
        assertEquals(testPlayerId2, chessQueue[1]);

        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.ConnectFour);
        QueueDatabaseManager.addPlayerToQueue(testPlayerId2, Game.ConnectFour);
        int[] connectFourQueue = QueueDatabaseManager.getAllPlayersInQueue(Game.ConnectFour);
        assertEquals(testPlayerId1, connectFourQueue[0]);
        assertEquals(testPlayerId2, connectFourQueue[1]);

        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.TicTacToe);
        QueueDatabaseManager.addPlayerToQueue(testPlayerId2, Game.TicTacToe);
        int[] ticTacToeQueue = QueueDatabaseManager.getAllPlayersInQueue(Game.TicTacToe);
        assertEquals(testPlayerId1, ticTacToeQueue[0]);
        assertEquals(testPlayerId2, ticTacToeQueue[1]);
    }

    @Test
    public void clearQueueTest(){
        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.Chess);
        assertEquals(1, QueueDatabaseManager.getAllPlayersInQueue(Game.Chess).length);
        QueueDatabaseManager.clearQueue(Game.Chess);
        assertEquals(0, QueueDatabaseManager.getAllPlayersInQueue(Game.Chess).length);

        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.ConnectFour);
        assertEquals(1, QueueDatabaseManager.getAllPlayersInQueue(Game.ConnectFour).length);
        QueueDatabaseManager.clearQueue(Game.ConnectFour);
        assertEquals(0, QueueDatabaseManager.getAllPlayersInQueue(Game.ConnectFour).length);

        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.TicTacToe);
        assertEquals(1, QueueDatabaseManager.getAllPlayersInQueue(Game.TicTacToe).length);
        QueueDatabaseManager.clearQueue(Game.TicTacToe);
        assertEquals(0, QueueDatabaseManager.getAllPlayersInQueue(Game.TicTacToe).length);
    }

    @Test
    public void getAndSetPlayerMatchmakingAttempt(){
        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.Chess);
        QueueDatabaseManager.setPlayerMatchmakingAttempts(testPlayerId1,Game.Chess,4);
        assertEquals(4,QueueDatabaseManager.getPlayerMatchmakingAttempts(testPlayerId1,Game.Chess));
    }

    @Test
    public void addMatchmakingAttemptTest(){
        QueueDatabaseManager.addPlayerToQueue(testPlayerId1, Game.Chess);
        QueueDatabaseManager.setPlayerMatchmakingAttempts(testPlayerId1,Game.Chess,4);
        QueueDatabaseManager.addPlayerMatchmakingAttempt(testPlayerId1,Game.Chess);
        assertEquals(5,QueueDatabaseManager.getPlayerMatchmakingAttempts(testPlayerId1,Game.Chess));
    }

    @Test
    public void getAndAddHostID(){
        assertEquals(0,QueueDatabaseManager.getAllHostIDs(Game.Chess).length);
        QueueDatabaseManager.addHostID(testPlayerId1, Game.Chess);

        int[] hostIDs = QueueDatabaseManager.getAllHostIDs(Game.Chess);
        assertEquals(1,hostIDs.length);
        assertEquals(testPlayerId1,hostIDs[0]);
    }

    @Test
    public void removeHostIDTest(){
        QueueDatabaseManager.addHostID(testPlayerId1, Game.Chess);
        QueueDatabaseManager.addHostID(testPlayerId2, Game.Chess);

        assertEquals(2,QueueDatabaseManager.getAllHostIDs(Game.Chess).length);

        QueueDatabaseManager.removeHostID(testPlayerId1, Game.Chess);

        assertEquals(1,QueueDatabaseManager.getAllHostIDs(Game.Chess).length);
        assertEquals(testPlayerId2,QueueDatabaseManager.getAllHostIDs(Game.Chess)[0]);
    }

    @Test
    public void clearHostIDTest(){
        QueueDatabaseManager.addHostID(testPlayerId1, Game.Chess);
        QueueDatabaseManager.addHostID(testPlayerId2, Game.Chess);

        assertEquals(2,QueueDatabaseManager.getAllHostIDs(Game.Chess).length);

        QueueDatabaseManager.clearAllHostIDs(Game.Chess);

        assertEquals(0,QueueDatabaseManager.getAllHostIDs(Game.Chess).length);
    }




}
