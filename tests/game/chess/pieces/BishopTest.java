package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;
import game.chess.ChessServerController;
import networking.requestMessages.GameAction;
import networking.requestMessages.MovePiece;
import org.junit.jupiter.api.Test;


import static game.chess.ChessPiece.TEAM_1;
import static game.chess.ChessPiece.TEAM_2;
import static org.junit.jupiter.api.Assertions.*;

class BishopTest {

    @Test
    void isValidRightMove() {
        ChessModel model = new ChessModel();
        King wking = new King(0,0,ChessPiece.TEAM_1);
        King bking = new King(7,0,ChessPiece.TEAM_2);
        Pawn pawn = new Pawn(1, 1, TEAM_1);
        Bishop bishop = new Bishop(7,6, ChessPiece.TEAM_1);
        model.setPieceAt( 0,0, wking);
        model.setPieceAt( 7,0, bking);
        model.setPieceAt( 7,6, bishop);
        model.setPieceAt(1, 1, pawn);
        model.whitePieceArray[9] = wking;
        model.whitePieceArray[10] = bishop;
        model.blackPieceArray[9] = bking;
        model.whitePieceArray[1] = pawn;


        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,6,4,3);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 3, bishop.getCol() );
        assertEquals( 4, bishop.getRow() );
    }
    @Test
    void isValidWrongMove() {
        ChessModel model = new ChessModel();
        King wking = new King(7,0,ChessPiece.TEAM_1);
        King bking = new King(0,0,ChessPiece.TEAM_2);
        Pawn pawn = new Pawn(1, 0, ChessPiece.TEAM_1);
        Bishop bishop = new Bishop(7,6, ChessPiece.TEAM_1);
        model.setPieceAt( 7,0, wking);
        model.setPieceAt( 0,0, bking);
        model.setPieceAt( 1,0, pawn);
        model.setPieceAt( 7,6, bishop);
        model.whitePieceArray[0] = wking;
        model.blackPieceArray[0] = bking;

        ChessServerController controllerCopy = new ChessServerController(model);
        controllerCopy.addPlayer( 1 );
        controllerCopy.addPlayer( 2 );


        MovePiece m = new MovePiece(7,6,3,2);
        GameAction action = new GameAction( m, 1 );
        controllerCopy.handleInput( action );


        assertEquals( 3, bishop.getCol() );
        assertEquals( 2, bishop.getRow() );
    }
}