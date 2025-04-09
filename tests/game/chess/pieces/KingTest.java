package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;
import game.chess.ChessServerController;
import networking.requestMessages.GameAction;
import networking.requestMessages.MovePiece;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KingTest {

    @Test
    void isValidMove() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 4, ChessPiece.TEAM_1);
        King bking = new King(7,0,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, wking);
        model.setPieceAt(6, 4, pawn);
        model.setPieceAt( 7,0, bking);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[1] = pawn;
        model.blackPieceArray[9] = bking;


        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,4,6,3);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 6, wking.getRow() );
        assertEquals( 3, wking.getCol() );
    }
    @Test
    void movingIntoAPiece() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn pawn = new Pawn(6, 4, ChessPiece.TEAM_1);
        King bking = new King(7,0,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, wking);
        model.setPieceAt(6, 4, pawn);
        model.setPieceAt( 7,0, bking);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[1] = pawn;
        model.blackPieceArray[9] = bking;


        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,4,6,4);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 7, wking.getRow() );
        assertEquals( 4, wking.getCol() );
    }
    @Test
    void takingAPiece() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn wpawn = new Pawn(6, 4, ChessPiece.TEAM_1);
        King bking = new King(7,0,ChessPiece.TEAM_2);
        Pawn bpawn = new Pawn(6, 4, ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, wking);
        model.setPieceAt(6, 3, wpawn);
        model.setPieceAt( 7,0, bking);
        model.setPieceAt(6, 4, bpawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[1] = wpawn;
        model.blackPieceArray[9] = bking;
        model.whitePieceArray[1] = bpawn;


        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,4,6,4);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 6, wking.getRow() );
        assertEquals( 4, wking.getCol() );
    }
    @Test
    void successfulCastle() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn wpawn = new Pawn(6, 4, ChessPiece.TEAM_1);
        Pawn wrook = new Pawn(7, 0, ChessPiece.TEAM_1);
        King bking = new King(7,0,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, wking);
        model.setPieceAt(6, 3, wpawn);
        model.setPieceAt(7, 0, wrook);
        model.setPieceAt( 7,0, bking);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[1] = wpawn;
        model.whitePieceArray[10] = wrook;
        model.blackPieceArray[9] = bking;


        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,4,7,2);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 7, wking.getRow() );
        assertEquals( 2, wking.getCol() );
    }
    @Test
    void failCastle() {
        ChessModel model = new ChessModel();
        King wking = new King(7,4, ChessPiece.TEAM_1);
        Pawn wpawn = new Pawn(6, 4, ChessPiece.TEAM_1);
        King bking = new King(7,0,ChessPiece.TEAM_2);
        model.setPieceAt( 7,4, wking);
        model.setPieceAt(6, 3, wpawn);
        model.setPieceAt( 7,0, bking);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[1] = wpawn;
        model.blackPieceArray[9] = bking;


        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,4,7,2);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 7, wking.getRow() );
        assertEquals( 4, wking.getCol() );
    }
}