package game.connect_four;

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
    void winBackwardDiagonal() {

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


    @Test
    void draw() {

    }

    @Test
    void dropPiece() {

    }
}