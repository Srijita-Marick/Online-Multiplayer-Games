package game.chess;

import game.GameStatus;
import game.tic_tac_toe.pieces.O;
import match_making.Game;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.MovePiece;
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
        controller.handleInput( a );
        MovePiece m = new MovePiece( 6, 1, 5, 1 );
        GameAction a2 = new GameAction( m, 6 );
        controller.handleInput(a2);
        MovePiece m2 = new MovePiece( 1, 1, 2, 1 );
        GameAction a3 = new GameAction( m2, 7 );
        GameState g = controller.handleInput(a3);
        assertNotEquals( GameStatus.DRAW, g.status() );

    }
}