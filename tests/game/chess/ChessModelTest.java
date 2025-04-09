package game.chess;

import game.Piece;
import match_making.Game;
import networking.requestMessages.GameAction;
import networking.requestMessages.MovePiece;
import game.chess.ChessPiece;
import game.chess.pieces.*;
import networking.requestMessages.PromotePawn;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    void castlingTest() {
        ChessModel model = new ChessModel();
        Rook castle = new Rook(7,7,ChessPiece.TEAM_1);
        King king = new King(7,4,ChessPiece.TEAM_1);
        King king2 = new King(0,4,ChessPiece.TEAM_2);
        model.setPieceAt( 7,7, castle );
        model.setPieceAt( 7,4, king );
        model.setPieceAt( 0,4, king2 );

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 23 );
        controllerCopy.addPlayer( 22 );


        MovePiece m = new MovePiece(7,4,6,7);
        GameAction action = new GameAction( m, 23 );
        controllerCopy.handleInput( action );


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
       //simulate a pawn is one move away from promoting
        Pawn pawn =(Pawn) chessModel.getPieceAt(6,7); //assume pawn is from team 1 and started at index 6, it should promote in row 0. i set it to row1 so that the move will not be blocked
        chessModel.setPieceAt(1,7,pawn); // set the piece  1 move away from promotion
        chessModel.setPieceAt(0,7,null); //set this to null to allow pawn movement
        chessModel.movePiece(0,7,pawn);
        assertTrue(chessModel.isAwaitingPromotion(),"Pawn should be in promotion row");
    }
    @Test
    void correctPawnRemovedFromList(){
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
    void promotPawn(){
        //check if promotion works, i.e the chosen piece is at the new location and the flag is removed
    }
}