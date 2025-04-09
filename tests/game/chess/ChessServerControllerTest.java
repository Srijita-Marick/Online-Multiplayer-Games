package game.chess;

import game.GameStatus;
import game.tic_tac_toe.pieces.O;
import match_making.Game;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.MovePiece;
import  networking.requestMessages.*;
import networking.requestMessages.OfferDraw;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChessServerControllerTest {

    @Test
    void testOfferDraw() {
        ChessServerController controller = new ChessServerController();
        controller.addPlayer( 6 );
        controller.addPlayer( 7 );

        OfferDraw d = new OfferDraw();
        GameAction a = new GameAction( d, 6 );
        GameState g  = controller.handleInput( a );
        assertNotEquals( GameStatus.DRAW, g.status(), "first" );
        MovePiece m = new MovePiece( 6, 1, 5, 1 );
        GameAction a2 = new GameAction( m, 6 );
        g =controller.handleInput(a2);
        assertNotEquals( GameStatus.DRAW, g.status(), "second" );
        MovePiece m2 = new MovePiece( 1, 1, 2, 1  );
        GameAction a3 = new GameAction( m2, 7 );
        g = controller.handleInput(a3);
        assertNotEquals( GameStatus.DRAW, g.status() );

    }@Test
    void testPawnPromotion() {
        ChessServerController controller = new ChessServerController();

        // Setup players
        controller.addPlayer(1); // assume playerID 1 is team 1 (white)
        controller.addPlayer(2); // playerID 2 is team 2 (black)

        // White pawn moves to promotion row
        MovePiece moveToPromotion = new MovePiece(6, 0, 7, 0); // white pawn moves from (6,0) to (7,0)
        GameAction movePawnToPromotion = new GameAction(moveToPromotion, 1);
        GameState stateAfterMove = controller.handleInput(movePawnToPromotion);

        // At this point, the promotion should be pending,
        // thus it should still be player 1's turn awaiting promotion
        assertEquals(GameStatus.PLAYING, stateAfterMove.status(),
                "Game should still be in progress awaiting promotion");

        // Try a move from player 2, which should fail due to promotion pending
        MovePiece blackInvalidMove = new MovePiece(1, 0, 2, 0);
        GameAction invalidMoveDuringPromotion = new GameAction(blackInvalidMove, 2);
        GameState stateAfterInvalidMove = controller.handleInput(invalidMoveDuringPromotion);

        // It should still be player 1's turn, since promotion wasn't done yet
        assertEquals(stateAfterMove.players().current().getPlayerID(), stateAfterInvalidMove.players().current().getPlayerID(),
                "State should be unchanged when another player moves during pending promotion");

        // Now, player 1 finally promotes the pawn
        PromotePawn promoteToQueen = new PromotePawn(7, 0, PromotePawn.Promotion.Queen);
        GameAction promotionAction = new GameAction(promoteToQueen, 1);
        GameState stateAfterPromotion = controller.handleInput(promotionAction);

        // After promotion, turn should now advance to player 2.
        // by performing a valid player 2 move now to check if it gets processed.
        MovePiece blackValidMove = new MovePiece(1, 1, 2, 1);
        GameAction validMoveAfterPromotion = new GameAction(blackValidMove, 2);
        GameState stateAfterBlackMove = controller.handleInput(validMoveAfterPromotion);

        // Game should accept this move now, meaning promotion process was successfully finished
        assertNotEquals(stateAfterPromotion, stateAfterBlackMove,
                "State should change after a valid move from player 2 post-promotion");
    }
}