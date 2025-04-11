package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;
import game.chess.ChessServerController;
import networking.requestMessages.GameAction;
import networking.requestMessages.GameState;
import networking.requestMessages.MovePiece;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    @Test
    void isFirstMoveWhite() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 1, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,1, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,1, bpawn);
        model.setPieceAt(6, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,1,4,1);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        assertEquals( 1, pawn.getCol() );
        assertEquals( 4, pawn.getRow() );
    }
    @Test
    void isFirstMoveBlack() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 1, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,1, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,1, bpawn);
        model.setPieceAt(6, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,1,4,1);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        m = new MovePiece(1,1,3,1);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 1, bpawn.getCol() );
        assertEquals( 3, bpawn.getRow() );
    }

    @Test
    void isNotFirstMoveWhite() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 2, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,1, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,1, bpawn);
        model.setPieceAt(6, 2, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,2,4,2);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        m = new MovePiece(1,1,3,1);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );
        m = new MovePiece(4,2,2,2);
        action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        assertEquals( 2, pawn.getCol() );
        assertEquals( 4, pawn.getRow() );
    }
    @Test
    void isNotFirstMoveBlack() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 2, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,1, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,1, bpawn);
        model.setPieceAt(6, 2, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,2,4,2);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        m = new MovePiece(1,1,3,1);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        m = new MovePiece(4,2,3,2);
        action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        m = new MovePiece(3,1,5,1);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 1, bpawn.getCol() );
        assertEquals( 3, bpawn.getRow() );
    }

    @Test
    void isValidWhitePawn() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 1, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,1, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,1, bpawn);
        model.setPieceAt(6, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,1,5,1);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        assertEquals( 1, pawn.getCol() );
        assertEquals( 5, pawn.getRow() );
    }
    @Test
    void isValidBlackPawn() {
        //test that black pawns can move one square from starting position
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 1, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,1, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,1, bpawn);
        model.setPieceAt(6, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,1,5,1);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(1,1,2,1);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 1, bpawn.getCol() );
        assertEquals( 2, bpawn.getRow() );
    }

    @Test
    void isValidWhitePawnNotStart() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(3, 1, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(1,0, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 1,0, bpawn);
        model.setPieceAt(3, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[1] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(3,1,1,1);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );

        assertEquals( 1, pawn.getCol() );
        assertEquals( 2, pawn.getRow() );
    }
    @Test
    void isValidBlackPawnNotStart() {
        //test that black pawns can move one square from starting position
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 1, ChessPiece.TEAM_1);
        Pawn bpawn = new Pawn(4,0, ChessPiece.TEAM_2);
        King bking = new King(7,4,ChessPiece.TEAM_2);

        model.setPieceAt( 0,4, wking);
        model.setPieceAt( 7,4, bking);
        model.setPieceAt( 4,0, bpawn);
        model.setPieceAt(6, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = pawn;
        model.blackPieceArray[9] = bking;
        model.blackPieceArray[1] = bpawn;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );

        MovePiece m = new MovePiece(6,1,5,1);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );
        m = new MovePiece(4,0,5,0);
        action = new GameAction( m, 2 );
        controllerCopy.handleInput( action );

        assertEquals( 0, bpawn.getCol() );
        assertEquals( 5, bpawn.getRow() );
    }




    @Test
    void isValidAttackPattern() {
    }

    @Test
    void promote() {
    }

    @Test
    void isPromotionRow() {
    }

    @Test
    void setAwaitingPromotion() {
    }

    @Test
    void isAwaitingPromotion() {
    }
}