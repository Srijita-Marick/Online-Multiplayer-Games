package game.tic_tac_toe;

import networking.requestMessages.GameAction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeServerControllerTest {

    TicTacToeServerController controller;
    @BeforeEach
    void setUp(){
        controller = new TicTacToeServerController();
    }

    /**
     * Tests to ensure the correct IDs are added when adding players
     */
    @Test
    void addPlayer1() {
        // start by adding two players
        controller.addPlayer(55);
        controller.addPlayer(66);

        // make sure both players are in the list
        assertEquals(controller.getPlayerIDs(),new ArrayList<Integer>(Arrays.asList(55,66)));

    }

    /**
     * Tests what happens when you try to add too many players
     */
    @Test
    void addPlayer2() {
        // start by adding two players so that we are at max capacity
        controller = new TicTacToeServerController(new int[]{1,2});

        // when we try to add another player, it should throw an IllegalStateException
        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->controller.addPlayer(3) );

        // double check that the error message is correct
        String expectedMessage = "No more players may join the game.";
        assertEquals(exception.getMessage(),expectedMessage);
    }

    /**
     * Tests what happens when the same player tries to join twice
     */
    @Test
    void addPlayer3() {
        // start by adding player with userID 1
        controller.addPlayer(1);

        // when we try to add another player with userID 1 (aka the same player) then we want an exception
        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->controller.addPlayer(1) );

        // double check that the error message is correct
        String expectedMessage = "Player already joined.";
        assertEquals(exception.getMessage(),expectedMessage);

    }


    /**
     * Tests that a player is removed successfully
     */
    @Test
    void removePlayer() {
        // add player 5
        controller.addPlayer(5);
        // remove player 5
        controller.removePlayer(5);
        // now check to make sure that player 5 is gone
        assertEquals(controller.getPlayerIDs(), new ArrayList<>());
    }

    @Test
    void handleInput() {

    }
}