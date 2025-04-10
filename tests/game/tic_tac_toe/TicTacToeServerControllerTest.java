package game.tic_tac_toe;

import game.GameStatus;
import game.Piece;
import game.connect_four.ConnectFourModel;
import game.connect_four.ConnectFourServerController;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;
import game.tic_tac_toe.pieces.O;
import game.tic_tac_toe.pieces.X;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.PlacePiece;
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
    void handleInput1() {
        controller = new TicTacToeServerController(new int[]{1,2});
        PlacePiece p = new PlacePiece(2,2);
        GameAction a = new GameAction(p, 1);
        GameState g = controller.handleInput(a);
        assertEquals(g.status(), GameStatus.PLAYING);
    }

    /**
     * Test that you cannot play when not your turn
     */
    @Test
    void handleInput2() {
        controller = new TicTacToeServerController(new int[]{1,2});
        PlacePiece p = new PlacePiece(1,1);
        GameAction a = new GameAction(p, 2);

        // make sure an exception is thrown when not your turn
        Exception exception = assertThrows(IllegalStateException.class, () -> controller.handleInput(a));

        // double check that the error message is correct
        String expectedMessage = "It is not your turn!";
        assertEquals(exception.getMessage(),expectedMessage);
    }

    @Test
    void handleInputMoveDraw() {
        /*TicTacToeModel model = new TicTacToeModel();
        X x = new X();
        O o = new O();

        model.setPieceAt(0,0,x);
        model.setPieceAt(0,1,x);
        model.setPieceAt(0,2,o);
        model.setPieceAt(1,0,x);
        model.setPieceAt(1,1,x);
        model.setPieceAt(1,2,o);
        model.setPieceAt(2,0,o);
        model.setPieceAt(2,1,o);
        model.setPieceAt(2,2,x);

        controller = new TicTacToeServerController(new int[]{1,2});

        Piece[][] board = model.getBoard();
        PlacePiece p = new PlacePiece(2,2);
        GameAction a = new GameAction(p, 1);
        GameState g = controller.handleInput(a);
        assertEquals(g.status(), GameStatus.DRAW);*/
    }
}