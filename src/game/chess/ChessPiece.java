package game.chess;

import game.GameModel;
import game.Piece;
import game.chess.pieces.King;
import game.chess.pieces.Knight;

public abstract class ChessPiece extends Piece {
    /*
    Example of declaring static characters for piece symbols (to be used in piece constructor).
     */
    public static final char KING_HOLLOW = '♔';
    public static final char QUEEN_HOLLOW = '♕';
    public static final char ROOK_HOLLOW = '♖';
    public static final char BISHOP_HOLLOW = '♗';
    public static final char KNIGHT_HOLLOW = '♘';
    public static final char PAWN_HOLLOW = '♙';

    public static final char KING_SOLID = '♚';
    public static final char QUEEN_SOLID = '♛';
    public static final char ROOK_SOLID = '♜';
    public static final char BISHOP_SOLID = '♝';
    public static final char KNIGHT_SOLID = '♞';
    public static final char PAWN_SOLID = '♟';

    /**
     * The ID of the team that should start at the bottom of the board and go first.
     */
    public static final long TEAM_1 = 1;
    /**
     * The ID of the team that should start at the top of the board and go second.
     */
    public static final long TEAM_2 = 2;

    public ChessPiece(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    public abstract boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game );

    //public abstract boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game);
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == null || targetPiece.getOwnerID() == this.getOwnerID() || targetPiece instanceof King) {
            return false;
        }
        if (this.getOwnerID() == TEAM_1){
            for (int i = 0; i < game.whitePieceArray.length; i++) {
                if (game.whitePieceArray[i].getCol() == endCol && game.whitePieceArray[i].getRow() == endRow){
                    game.whitePieceArray[i] = (ChessPiece) GameModel.NO_PIECE;
                }
            }
        }else if (this.getOwnerID() == TEAM_2){
            for (int i = 0; i < game.blackPieceArray.length; i++) {
                if (game.blackPieceArray[i].getCol() == endCol && game.blackPieceArray[i].getRow() == endRow){
                    game.blackPieceArray[i] = (ChessPiece) GameModel.NO_PIECE;
                }
            }
        }
        ChessPiece[] opponentPieces;
        if (TEAM_1 == targetPiece.getOwnerID()) {
            opponentPieces =  game.whitePieceArray;
        }else {
            opponentPieces = game.blackPieceArray;
        }
        for (int i = 0; i < opponentPieces.length; i++) {
            if (opponentPieces[i] == targetPiece) {
                if (opponentPieces[i].getRow() == endRow && opponentPieces[i].getCol() == endCol){
                    opponentPieces = no_piece;
                }
            }
        }
        return true;
    }
}
