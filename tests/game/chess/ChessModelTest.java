package game.chess;

import match_making.Game;
import networking.requestMessages.GameAction;
import networking.requestMessages.MovePiece;
import game.chess.ChessPiece;
import game.chess.pieces.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChessModelTest {
    //public static ChessServerController controller = new ChessServerController();

    @Test
    void initializePieces() {
    }

    @Test
    void movePiece() {
    }

    @Test
    void castlingTest() {
        ChessModel model = new ChessModel();
        Rook castle = new Rook(0,7,'W',ChessPiece.TEAM_1);
        King king = new King(0,4,'W',ChessPiece.TEAM_1);
        model.setPieceAt( 0,7, castle );
        model.setPieceAt( 0,4, king );

//        ChessServerController controllerCopy = new ChessServerController(model);
//        controllerCopy.addPlayer( 23 );
//        controllerCopy.addPlayer( 22 );
//        MovePiece m = new MovePiece(4,7,6,7);
//        GameAction action = new GameAction( m, 22 );
//        controllerCopy.handleInput( action );
        model.movePiece(0, 6, king);
        assertEquals( 6, king.getCol() );
        assertEquals( 5, castle.getCol() );
    }

    @Test
    void isClearPath() {
    }

    @Test
    void isStalemate() {
    }

    @Test
    void isCheckmate() {
    }

    @Test
    void isKingUnderAttack() {
    }

    @Test
    void isUnderAttack() {
    }

    @Test
    void isDraw() {
    }

    @Test
    void getOpponentOwnerID() {
    }
    @Test
    void isAwaitingPromotion(){

    }
    @Test
    void correctPawnRemovedFromList(){
    }
    @Test
    void promotPawn(){
        //check if promotion works, i.e the chosen piece is at the new location and the flag is removed
    }
}