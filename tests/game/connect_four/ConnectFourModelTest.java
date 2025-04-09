package game.connect_four;

import game.Piece;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;
import networking.requestMessages.BlockUser;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ConnectFourModelTest {

    @Test
    void winRowSuccessful() {
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,1 );
        RedCircle r3 = new RedCircle( 5,3 );
        RedCircle r4 = new RedCircle( 5,4 );
        RedCircle r2 = new RedCircle( 5,2 );
        model.setPieceAt( 5,1,r );
        model.setPieceAt( 5,2,r2 );
        model.setPieceAt( 5,3,r3 );
        model.setPieceAt( 5,4,r4 );
        assertTrue( model.winRow( r2 ), "board \n" + Arrays.deepToString( model.getBoard() ) );
    }
    @Test
    void winRowFailed() {
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,1 );
        BlueCircle b2 = new BlueCircle( 5,2 );
        RedCircle r3 = new RedCircle( 5,3 );
        RedCircle r4 = new RedCircle( 5,4 );
        model.setPieceAt( 5,1,r );
        model.setPieceAt( 5,2,b2 );
        model.setPieceAt( 5,3,r3 );
        model.setPieceAt( 5,4,r4 );
        assertFalse( model.winRow( r4 ), "board \n" + Arrays.deepToString( model.getBoard() ) );
    }
    @Test
    void winRowFailed2() {
        //Test with blue
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,1 );
        BlueCircle b2 = new BlueCircle( 5,2 );
        RedCircle r3 = new RedCircle( 5,3 );
        RedCircle r4 = new RedCircle( 5,4 );
        model.setPieceAt( 5,1,r );
        model.setPieceAt( 5,2,b2 );
        model.setPieceAt( 5,3,r3 );
        model.setPieceAt( 5,4,r4 );
        assertFalse( model.winRow( b2 ), "board \n" + Arrays.deepToString( model.getBoard() ) );
    }
    @Test
    void testGetHorizontalLineLength(){
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,1 );
        RedCircle r3 = new RedCircle( 5,3 );
        RedCircle r4 = new RedCircle( 5,4 );
        RedCircle r2 = new RedCircle( 5,2 );
        model.setPieceAt( 5,1,r );
        model.setPieceAt( 5,2,r2 );
        model.setPieceAt( 5,3,r3 );
        model.setPieceAt( 5,4,r4 );
        model.getHorizontalLineLength( 5, 2, r2.getClass());
        assertTrue( model.getHorizontalLineLength( 5, 2, r2.getClass()) == 4 );
    }

    @Test
    void winBackwardDiagonalLeftEnd() {
        //Tests that backslash at the left end of the board will recognize a win
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,3 );
        //RedCircle rm = new RedCircle( 3,2 );
        RedCircle r2 = new RedCircle( 4,2 );
        RedCircle r3 = new RedCircle( 3,1 );
        RedCircle r4 = new RedCircle( 2,0 );
        model.setPieceAt( 5,3,r );
        model.setPieceAt( 4,2,r2 );
       // model.setPieceAt( 3,1,r3 );
        //model.setPieceAt( 2,0,r4 );

        model.setPieceAt( 3,1,r3 );
        model.setPieceAt( 2,0,r4 );

        assertTrue( model.winBackwardDiagonal( r2 ), "board \n" + Arrays.deepToString( model.getBoard() ) );

    }
    @Test
    void winBackwardDiagonalRightEnd() {
        //Tests that backslash at the right end of the board will recognize a win
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,4 );
        //RedCircle rm = new RedCircle( 3,2 );
        RedCircle r2 = new RedCircle( 4,5 );
        RedCircle r3 = new RedCircle( 3,6 );
        RedCircle r4 = new RedCircle( 2,7 );
        model.setPieceAt( 5,3,r );
        model.setPieceAt( 4,2,r2 );
        model.setPieceAt( 3,1,r3 );
        model.setPieceAt( 2,0,r4 );

        assertTrue( model.winBackwardDiagonal( r2 ), "board \n" + Arrays.deepToString( model.getBoard() ) );

    }
    @Test
    void winBackwardDiagonalMiddle() {
        //Tests for the bottom row not being 5 and that blue team can win
        ConnectFourModel model = new ConnectFourModel();
        BlueCircle r = new BlueCircle( 3,4 );
        //RedCircle rm = new RedCircle( 3,2 );
        BlueCircle r2 = new BlueCircle( 2,5 );
        BlueCircle r3 = new BlueCircle( 1,6 );
        BlueCircle r4 = new BlueCircle( 0,7 );
        model.setPieceAt( 5,3,r );
        model.setPieceAt( 4,2,r2 );
        model.setPieceAt( 3,1,r3 );
        model.setPieceAt( 2,0,r4 );

        assertTrue( model.winBackwardDiagonal( r2 ), "board \n" + Arrays.deepToString( model.getBoard() ) );

    }
    @Test
    void winBackwardDiagonalFailed() {
        ConnectFourModel model = new ConnectFourModel();
        RedCircle r = new RedCircle( 5,3 );
        //RedCircle rm = new RedCircle( 3,2 );
        RedCircle r2 = new RedCircle( 4,2 );
        RedCircle r3 = new RedCircle( 3,1 );
        //RedCircle r4 = new RedCircle( 2,0 );
        model.setPieceAt( 5,3,r );
        model.setPieceAt( 4,2,r2 );
        // model.setPieceAt( 3,1,r3 );
        //model.setPieceAt( 2,0,r4 );

        model.setPieceAt( 3,1,r3 );
        //model.setPieceAt( 2,0,r4 );

        assertFalse( model.winBackwardDiagonal( r2 ), "board \n" + Arrays.deepToString( model.getBoard() ) );

        assertTrue(model.draw(), "Board should be in a draw state:\n" + Arrays.deepToString(model.getBoard()));
    }

    @Test
    void winforwardDiagonal() {

    }

    @Test
    void winColumn() {

    }

    @Test
    void checkFull() {

    }

//fill the top row and then test a draw.
    @Test
    void draw() {
        ConnectFourModel model = new ConnectFourModel();
        for (int col = 0; col < ConnectFourModel.COLUMNS; col++) {//loop through every column in the top row
            Piece piece = (col % 2 == 0) ? new RedCircle(0, col) : new BlueCircle(0, col);// place red pieces at even columns of row and blue pieces at odd. hence alternating betwee the two on the board
            model.setPieceAt(0, col, piece);
        }
        //draw because board[0] should be full
        assertTrue(model.draw(), "Board should be in a draw state:\n" + Arrays.deepToString(model.getBoard()));
    }

    @Test
    void dropPiece() {

    }
}