package game.chess;

import game.GameServerController;
import game.GameStatus;
import game.Piece;
import game.PlayerController;
import game.chess.pieces.*;
import networking.requestMessages.*;


import java.util.ArrayList;

import static game.GameModel.NO_PIECE;
import static game.connect_four.ConnectFourPiece.TEAM_1;
import static game.tic_tac_toe.TicTacToeModel.TEAM_2;

public class ChessServerController extends GameServerController {
    public static final int MAX_PLAYERS = 2;
    public ArrayList<String> moveList = new ArrayList<String>();

    public ChessServerController() {
        super(new ChessModel(), MAX_PLAYERS);
        ChessModel chessModel = (ChessModel) this.model;
        chessModel.initializePieces();
    }

    @Override
    public void addPlayer(int playerID) {
        if (players.size() > 2) {
            throw new IllegalStateException("No more players may join the game.");
        }
        int team;
        if (players.size() % 2 == 0) {
            team = TEAM_1;
        } else {
            team = TEAM_2;
        }
        PlayerController player = new PlayerController(playerID, team);
        if (players.contains(player)) {
            throw new IllegalStateException("Player already joined.");
        }
        players.add(player);
    }

    @Override
    public void removePlayer(int playerID) {
        for (int i = 0; i < players.size() ; i++) {
            if(players.get(i).getPlayerID() == playerID){
                players.remove(i);
                break;
            }
        }
    }

    @Override
    public GameState handleInput(GameAction input) {
        ChessModel chessModel = (ChessModel) this.model;

        if(input.action() instanceof OfferDraw){
            int index = players.indexOf( players.current() );
            if(players.current().getPlayerID() == input.playerID()){
                //
                players.current().setWantToDraw(true);
            }
            else{

                if (index ==1){
                    index = 0;
                }else{
                    index = 1;
                }
                players.get( index ).setWantToDraw(true);
            }
            if(players.current().getWantToDraw() &&  players.get( index ).getWantToDraw()){
                status = GameStatus.DRAW;
                return getGameState();
            }
        }
        // Ask about the playerID TURN BASED
        if(input.playerID() == players.current().getPlayerID()){
            if(!chessModel.isCheckmate(players.current().getOwnerID())) {
                if(!chessModel.isStalemate()||! chessModel.isDraw()){
                    if (input.action() instanceof MovePiece) {
                        Piece targetPiece = chessModel.getPieceAt(((MovePiece) input.action()).toRow(), ((MovePiece) input.action()).toCol());
                        Piece piece = chessModel.getPieceAt( ((MovePiece) input.action()).fromRow(),((MovePiece) input.action()).fromCol() );
                        if(chessModel.movePiece(((MovePiece) input.action()).toRow(),((MovePiece) input.action()).toCol(), piece )){
                            players.next();
                            updateMoveList(((MovePiece) input.action()).toRow(), ((MovePiece) input.action()).toCol(), piece, targetPiece);
                        }
                    }
                    else if (input.action() instanceof ForfeitMatch) {
                        players.next();
                        status = GameStatus.WIN;
                    }
                }
                else {
                    status = GameStatus.DRAW;
                }
            }
            else{
                players.previous();
                status = GameStatus.WIN;

            }

        }

        return getGameState();

    }
    public void updateMoveList(int toRow, int toCol, Piece piece, Piece targetPiece){
        String move = getMove(toRow, toCol, piece, targetPiece);
        moveList.add(move);
    }

    public String getMove(int toRow, int toCol, Piece piece ,Piece targetPiece){
        String output = null;
        int startRow = piece.getRow();
        int startCol = piece.getCol();
        ArrayList<Integer> rows = new ArrayList<Integer>();
        ArrayList<String> columns = new ArrayList<String>();
        int castle = Math.abs(startCol - toCol);
        for (int i = 1; i < 9; i++) {
            rows.add(i);
        }
        columns.add(String.valueOf('a'));
        columns.add(String.valueOf('b'));
        columns.add(String.valueOf('c'));
        columns.add(String.valueOf('d'));
        columns.add(String.valueOf('e'));
        columns.add(String.valueOf('f'));
        columns.add(String.valueOf('g'));
        columns.add(String.valueOf('h'));
        if ((piece instanceof King) && castle == 2){
            if (rows.get(toCol) == 'c') {
                output = "O-O-O_";
            }else{
                output = "O-O___";
            }
            return output;
        }
        if (piece instanceof Bishop){
            output = output + "B";
        } else if (piece instanceof King) {
            output = output + "K";
        } else if (piece instanceof Knight) {
            output = output + "N";
        } else if (piece instanceof Pawn){
            output = output + "P";
        } else if (piece instanceof Queen) {
            output = output + "Q";
        } else if (piece instanceof Rook) {
            output = output + "R";
        }
        output = output + rows.get(startRow) + rows.get(startCol);
        if (targetPiece != NO_PIECE && targetPiece.getOwnerID() != piece.getOwnerID()){
            output = output + "x";
        }else {
            output = output + "o";
        }
        output = output + rows.get(toRow) + rows.get(toCol);
        return output;
    }/// piece from kill? to
}
