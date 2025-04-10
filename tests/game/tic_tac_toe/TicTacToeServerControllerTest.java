package game.tic_tac_toe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeServerControllerTest {

    TicTacToeServerController controller;
    @BeforeEach
    void setUp(){
        controller = new TicTacToeServerController();
    }

    /**
     * Tests what happens when you try to add too many players
     */
    @Test
    void addPlayer1() {
        // start by adding two players so that we are at max capacity
        controller = new TicTacToeServerController(new int[]{1,2});

        // when we try to add another player, it should throw an IllegalStateException
        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->controller.addPlayer(3) );

        // double check that the error message is correct
        String expectedMessage = "No more players may join the game.";
        assertEquals(exception.getMessage(),expectedMessage);
        controller.getPlayerIDs();
    }

    /**
     * Tests what happens when the same player tries to join twice
     */
    @Test
    void addPlayer2() {
        // start by adding player with userID 1
        controller.addPlayer(1);

        // when we try to add another player with userID 1 (aka the same player) then we want an exception
        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->controller.addPlayer(1) );

        // double check that the error message is correct
        String expectedMessage = "Player already joined.";
        assertEquals(exception.getMessage(),expectedMessage);

    }


    @Test
    void removePlayer() {
    }

    @Test
    void handleInput() {
    }
}