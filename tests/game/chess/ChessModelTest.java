package game.chess;

import game.GameStatus;
import game.Piece;
import match_making.Game;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.MovePiece;
import game.chess.ChessPiece;
import game.chess.pieces.*;
import networking.requestMessages.PromotePawn;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ChessModelTest {
    //public static ChessServerController controller = new ChessServerController();
    private ChessModel chessModel;
    @BeforeEach
    void setUp() {
        chessModel = new ChessModel();
        chessModel.initializePieces(); //set up the board in an initial configuration
    }
    @Test
    void initializePieces() {
    }

    @Test
    void movePiece() {

    }
    @Test
    void castlingWhiteKingMoveTest() {
        ChessModel model = new ChessModel();
        Rook castle = new Rook(7,7,ChessPiece.TEAM_1);
        King king = new King(6,4,ChessPiece.TEAM_1);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,7, castle );
        model.setPieceAt( 6,4, king );
        model.setPieceAt( 0,4, king2 );
        model.whitePieceArray[9] = king;
        model.whitePieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 23 );
        controllerCopy.addPlayer( 22 );

        MovePiece m = new MovePiece(6,4,7,4);
        GameAction action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );
        m = new MovePiece(7,4,7,6);
        action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );

        assertEquals( 7, castle.getCol() );
        assertEquals( 4, king.getCol() );
    }
    @Test
    void castlingWhiteRookMoveTest() {
        ChessModel model = new ChessModel();
        Rook castle = new Rook(6,7,ChessPiece.TEAM_1);
        King king = new King(7,4,ChessPiece.TEAM_1);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 6,7, castle );
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,4, king2 );
        model.whitePieceArray[9] = king;
        model.whitePieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 23 );
        controllerCopy.addPlayer( 22 );


        MovePiece m = new MovePiece(6,7,7,7);
        GameAction action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );
        m = new MovePiece(7,4,7,6);
        action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );

        assertEquals( 7, castle.getCol() );
        assertEquals( 4, king.getCol() );
    }

    @Test
    void castlingWhiteRightTest() {
        ChessModel model = new ChessModel();
        Rook castle = new Rook(7,7,ChessPiece.TEAM_1);
        King king = new King(7,4,ChessPiece.TEAM_1);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,7, castle );
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,4, king2 );
        model.whitePieceArray[9] = king;
        model.whitePieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 23 );
        controllerCopy.addPlayer( 22 );


        MovePiece m = new MovePiece(7,4,7,6);
        GameAction action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );


        assertEquals( 5, castle.getCol() );
        assertEquals( 6, king.getCol() );
    }
    @Test
    void castlingWhiteLeftTest() {
        ChessModel model = new ChessModel();
        Rook castle = new Rook(7,0,ChessPiece.TEAM_1);
        King king = new King(7,4,ChessPiece.TEAM_1);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,0, castle );
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,4, king2 );
        model.whitePieceArray[9] = king;
        model.whitePieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 23 );
        controllerCopy.addPlayer( 22 );


        MovePiece m = new MovePiece(7,4,7,2);
        GameAction action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );


        assertEquals( 2, king.getCol() );
        assertEquals( 3, castle.getCol() );
    }
    @Test
    void castlingBlackKingMoveTest() {
        ChessModel model = new ChessModel();
        King king = new King(7,4,ChessPiece.TEAM_1);
        Rook castle = new Rook(0,7,ChessPiece.TEAM_2);
        King king2 = new King(1,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,7, castle );
        model.setPieceAt( 1,4, king2 );
        model.whitePieceArray[9] = king;
        model.blackPieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(7,4,6,4);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(1,4,0,4);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );
        m = new MovePiece(6,4,7,4);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );
        m = new MovePiece(0,4,0,6);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 7, castle.getCol() );
        assertEquals( 4, king2.getCol() );
    }
    @Test
    void castlingBlackRookMoveTest() {
        ChessModel model = new ChessModel();
        King king = new King(7,4,ChessPiece.TEAM_1);
        Rook castle = new Rook(1,7,ChessPiece.TEAM_2);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 1,7, castle );
        model.setPieceAt( 0,4, king2 );
        model.whitePieceArray[9] = king;
        model.blackPieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(7,4,6,4);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(1,7,0,7);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );
        m = new MovePiece(6,4,7,4);
        action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(0,4,0,6);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 7, castle.getCol() );
        assertEquals( 4, king2.getCol() );
    }
    @Test
    void castlingBlackRightTest() {
        ChessModel model = new ChessModel();
        King king = new King(7,4,ChessPiece.TEAM_1);
        Rook castle = new Rook(0,7,ChessPiece.TEAM_2);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,7, castle );
        model.setPieceAt( 0,4, king2 );
        model.whitePieceArray[9] = king;
        model.blackPieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(7,4,6,4);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(0,4,0,6);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 5, castle.getCol() );
        assertEquals( 6, king2.getCol() );
    }
    @Test
    void castlingBlackLeftTest() {
        ChessModel model = new ChessModel();
        King king = new King(7,4,ChessPiece.TEAM_1);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        Rook castle = new Rook(0,0,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,4, king2 );
        model.setPieceAt( 0,0, castle );
        model.whitePieceArray[9] = king;
        model.blackPieceArray[10] = castle;
        model.blackPieceArray[9] = king2;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(7,4,6,4);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(0,4,0,2);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );


        assertEquals( 2, king2.getCol() );
        assertEquals( 3, castle.getCol() );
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
       //simulate a pawn is one move away from promoting
        Pawn pawn =(Pawn) chessModel.getPieceAt(6,7); //assume pawn is from team 1 and started at index 6, it should promote in row 0. i set it to row1 so that the move will not be blocked
        chessModel.setPieceAt(1,7,pawn); // set the piece  1 move away from promotion
        chessModel.setPieceAt(0,7,null); //set this to null to allow pawn movement
        chessModel.movePiece(0,7,pawn);
        assertTrue(chessModel.isAwaitingPromotion(),"Pawn should be in promotion row");
    }
    //check if promotion works, i.e the chosen piece is at the new location and the flag is removed
    @Test
    void pawnPromotion() {
        Pawn pawn = (Pawn) chessModel.getPieceAt(1,0); //pawn should be team 2 now
        chessModel.setPieceAt(6,0,pawn); //set the pawn one move away from promotion
        chessModel.setPieceAt(7,0,null);//clear path
        chessModel.movePiece(7,0,pawn);

        //ensure pawn is initially in the array
        boolean pawnInArray = false;
        for (ChessPiece piece : chessModel.blackPieceArray) {
            if (piece.equals(pawn)) {
                pawnInArray = true;
                break;
            }
        }
        assertTrue(pawnInArray, "Original pawn should be in the array at first");

        chessModel.promotePawn(7,0, PromotePawn.Promotion.Queen);//promote to queen

        // Check if the pawn has been replaced by a Queen
        ChessPiece promotedPiece = (ChessPiece) chessModel.getPieceAt(7, 0);
        assertInstanceOf(Queen.class, promotedPiece, "Pawn should be promoted to a Queen");
        assertEquals(ChessPiece.TEAM_2, promotedPiece.getOwnerID(), "Promoted piece should have the correct team ID");

        // Ensure the original pawn is no longer in the array and replaced by the new Queen
        boolean foundOriginalPawn = false;
        for (ChessPiece piece : chessModel.blackPieceArray) {
            if (piece.equals(pawn)) {
                foundOriginalPawn = true;
                break;
            }
        }
        assertFalse(foundOriginalPawn, "Original pawn should no longer be in the array");
    }
    @Test
    void shouldNotPromotePawn(){
        // Place a pawn just before the promotion row but with a blocking piece
        Pawn pawn = (Pawn)chessModel.getPieceAt(1,0); //get a pawn from team 2
        chessModel.setPieceAt(6, 0, pawn); //objective is to go to promotion row
        ChessPiece blockingPiece = (ChessPiece) chessModel.getPieceAt(7,0); //should be a blocking peace right now at (7,0) probably a knight

        // Attempt to move the pawn into the promotion row where there is another piece blocking the way
        boolean moveSuccessful = chessModel.movePiece(7, 0, pawn);

        // Check move should fail due to blocking piece
        assertFalse(moveSuccessful, "Move should fail due to blocking piece");

        // Ensure pawn is still in its original place and not promoted
        assertSame(pawn, chessModel.getPieceAt(6, 0), "Pawn should still be at its original place");
        assertSame(blockingPiece,chessModel.getPieceAt(7, 0), "The blocking piece should prevent the pawn from moving");

        // Verify pawn is not awaiting promotion
        assertFalse(pawn.isAwaitingPromotion(), "Pawn should not be awaiting promotion");

        // Ensure the original pawn is still in the array
        boolean foundPawn = false;
        for (ChessPiece piece : chessModel.blackPieceArray) {
            if (piece.equals(pawn)) {
                foundPawn = true;
                break;
            }
        }
        assertTrue(foundPawn, "Original pawn should still be in the array");

        // Attempt to promote incorrectly
        chessModel.promotePawn(6, 0, PromotePawn.Promotion.Queen);
        assertFalse(chessModel.getPieceAt(6, 0) instanceof Queen, "Pawn should not be promoted since the move was invalid");
    }
}