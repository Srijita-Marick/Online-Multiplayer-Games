package game.chess;

import game.GameModel;
import game.Piece;
import game.chess.pieces.*;
import game.chess.pieces.King;

public class ChessModel extends GameModel {
    /**
     * In Chess, we will assume that "rows" represent the rank.
     * <p></p>
     * Indices 0-7 (from-to) in the first Piece[][] dimension are ranks 8-1 (from-to).
     */
    public static final int ROWS = 8;
    /**
     * In Chess, we will assume that "columns" represent the file.
     * <p></p>
     * Indices 0-7 (from-to) in the second Piece[][] dimension are files a-h (from-to).
     */
    public static final int COLUMNS = 8;
    public static final Class<?> PIECE_CLASS = ChessPiece.class;
    public ChessPiece[] whitePieceArray = new ChessPiece[16];
    public ChessPiece[] blackPieceArray = new ChessPiece[16];

    public ChessModel() {
        super(new ChessPiece[ROWS][COLUMNS]);
    }

    protected void initializePieces(){
        for (int count = 0; count < 8; count++) {
            for(int col = 0; col < COLUMNS; col++) {
                Pawn pawn = new Pawn( 1,col,'B',ChessPiece.TEAM_2 );
                blackPieceArray[count] = pawn;
                Pawn pawn2 = new Pawn( 6,col,'W',ChessPiece.TEAM_1 );
                whitePieceArray[count] = pawn;
            }
        }
        // Set the array index
        int count = 8;
        // Initialize the Rooks for both teams
        Rook wRook = new Rook( 7,0,'W',ChessPiece.TEAM_1 );
        whitePieceArray[count] = wRook;
        Rook bRook = new Rook( 0,0,'B',ChessPiece.TEAM_2 );
        blackPieceArray[count] = bRook;
        count++;

        Rook wRook2 = new Rook( 7,7,'W',ChessPiece.TEAM_1 );
        whitePieceArray[count] = wRook2;
        Rook bRook2 = new Rook( 0,7,'B',ChessPiece.TEAM_2 );
        blackPieceArray[count] = bRook2;
        count++;

        // Initialize the Knight for both teams
        Knight wKnight = new Knight( 7,1, 'W', ChessPiece.TEAM_1 );
        whitePieceArray[count] = wKnight;
        Knight bKnight = new Knight( 0,1, 'B', ChessPiece.TEAM_2 );
        blackPieceArray[count] = bKnight;
        count++;
        Knight wKnight2 = new Knight( 7,6, 'W', ChessPiece.TEAM_1 );
        whitePieceArray[count] = wKnight2;
        Knight bKnight2 = new Knight( 0,6, 'B', ChessPiece.TEAM_2 );
        blackPieceArray[count] = bKnight2;
        count++;
        // Initialize the bishops for both teams
        Bishop wBishop = new Bishop( 7,2,'W',ChessPiece.TEAM_1 );
        whitePieceArray[count] = wBishop;
        Bishop bBishop = new Bishop( 0,2,'B',ChessPiece.TEAM_2 );
        blackPieceArray[count] = bBishop;
        count++;

        Bishop wBishop2 = new Bishop( 7,5,'W',ChessPiece.TEAM_1 );
        whitePieceArray[count] = wBishop2;
        Bishop bBishop2 = new Bishop( 0,5,'B',ChessPiece.TEAM_2 );
        blackPieceArray[count] = bBishop2;
        count++;

        // Initialize the Queens for both teams
        Queen wQueen = new Queen( 7,3,'W',ChessPiece.TEAM_1 );
        whitePieceArray[count] = wQueen;
        Queen bQueen = new Queen( 0,3,'B',ChessPiece.TEAM_2 );
        blackPieceArray[count] = bQueen;
        count++;
        // Initialize the Kings for both teams
        King wKing = new King( 7,4,'W',ChessPiece.TEAM_1 );
        whitePieceArray[count] = wKing;
        King bKing = new King( 0,4,'B',ChessPiece.TEAM_2 );
        blackPieceArray[count] = bKing;
    }
    // TODO Maybe this should be a boolean since what if a move fails?
    @Override
    public void movePiece(int toRow, int toCol, Piece piece) {
        /*
        TODO: Handle movement validation depending on piece type.
        The Knight does not need an unobstructed path.
        The Pawn has a separate attack pattern from its regular movement pattern.
        Make sure to use the Pawn's isValidMovementPattern() vs isValidAttackPattern() appropriately.
        The King should not be able to make moves that will force it into check.
        We should make a separate helper method for determining if a piece can be attacked from some position.
         */
        if (piece instanceof Bishop){
            Bishop bishop = (Bishop) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (bishop.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof King){
            King king = (King) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            boolean castle = Math.abs(toCol - startCol) == 2;
            if (castle){
                //TODO perhaps exceptions is wrong
                if ( startRow - toRow == 7 && piece.getOwnerID() == ChessPiece.TEAM_1){
                    //Check that the king hasn't moved
                    if(king.hasMove){
                        //TODO how to check if king in check
                        if(!check){
                            if(toCol == 6){
                                if(getPieceAt( toRow,7 ) != NO_PIECE && getPieceAt( toRow,7 ).getOwnerID() != ChessPiece.TEAM_2 ) {
                                    Rook rook = (Rook) getPieceAt( toRow, 7 );
                                    if(!rook.hasMoved){
                                        //TODO Logic for checking if the king is in check after the move
                                        if(!squareUnderAttack(toRow,toCol)){
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for(int i = 1; i < rook.getCol() - king.getCol(); i++){
                                                if(getPieceAt( toRow, startCol + i ) != NO_PIECE){
                                                    emptySquares = false;
                                                }
                                            }
                                            if(emptySquares){
                                                movePiece( toRow, toCol, king );
                                                movePiece( toRow, toCol - 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            }
                                            else{
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        }
                                        else{
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    }
                                    else{
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            }
                            else if (toCol == 2) {
                                if(getPieceAt( toRow,0 ) != NO_PIECE && getPieceAt( toRow,0 ).getOwnerID() != ChessPiece.TEAM_2 ) {
                                    Rook rook = (Rook) getPieceAt( toRow, 0 );
                                    if(!rook.hasMoved){
                                        //TODO Logic for checking if the king is in check after the move
                                        if(!squareUnderAttack(toRow,toCol)){
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for(int i = 1; i < king.getCol() - rook.getCol(); i++){
                                                if(getPieceAt( toRow, startCol + i ) != NO_PIECE){
                                                    emptySquares = false;
                                                }
                                            }
                                            if(emptySquares){
                                                movePiece( toRow, toCol, king );
                                                movePiece( toRow, toCol + 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            }
                                            else{
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        }
                                        else{
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    }
                                    else{
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            }
                            else{
                                throw new IllegalArgumentException("The king cannot move two squares unless castling.");
                            }
                        }
                        else{
                            throw new IllegalArgumentException("The king cannot castle when in check");
                        }
                    }
                }
                else if (startRow - toRow == 0 && piece.getOwnerID() == ChessPiece.TEAM_2) {
                    //Check that the king hasn't moved
                    if(king.hasMove){
                        //TODO how to check if king in check
                        if(!check){
                            if(toCol == 6){
                                if(getPieceAt( toRow,7 ) != NO_PIECE && getPieceAt( toRow,7 ).getOwnerID() != ChessPiece.TEAM_1 ) {
                                    Rook rook = (Rook) getPieceAt( toRow, 7 );
                                    if(!rook.hasMoved){
                                        //TODO Logic for checking if the king is in check after the move
                                        if(!squareUnderAttack(toRow,toCol)){
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for(int i = 1; i < rook.getCol() - king.getCol(); i++){
                                                if(getPieceAt( toRow, startCol + i ) != NO_PIECE){
                                                    emptySquares = false;
                                                }
                                            }
                                            if(emptySquares){
                                                movePiece( toRow, toCol, king );
                                                movePiece( toRow, toCol - 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            }
                                            else{
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        }
                                        else{
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    }
                                    else{
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            }
                            else if (toCol == 2) {
                                if(getPieceAt( toRow,0 ) != NO_PIECE && getPieceAt( toRow,0 ).getOwnerID() != ChessPiece.TEAM_1 ) {
                                    Rook rook = (Rook) getPieceAt( toRow, 0 );
                                    if(!rook.hasMoved){
                                        //TODO Logic for checking if the king is in check after the move
                                        if(!squareUnderAttack(toRow,toCol)){
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for(int i = 1; i < king.getCol() - rook.getCol(); i++){
                                                if(getPieceAt( toRow, startCol + i ) != NO_PIECE){
                                                    emptySquares = false;
                                                }
                                            }
                                            if(emptySquares){
                                                movePiece( toRow, toCol, king );
                                                movePiece( toRow, toCol + 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            }
                                            else{
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        }
                                        else{
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    }
                                    else{
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            }
                            else{
                                throw new IllegalArgumentException("The king cannot move two squares unless castling.");
                            }
                        }
                        else{
                            throw new IllegalArgumentException("The king cannot castle when in check");
                        }
                    }

                }

            }else{
                if (king.isValid(startRow, startCol, toRow, toCol, this)){
                    super.movePiece(toRow, toCol, piece);
                }
            }
        }
        else if (piece instanceof Knight){
            Knight knight = (Knight) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (knight.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof Pawn){
            Pawn pawn = (Pawn) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (pawn.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof Queen){
            Queen queen = (Queen) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (queen.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof Rook){
            Rook rook = (Rook) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (rook.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else {
            System.out.print("error in 'ChessModel.java' ");
        }
    }

    public boolean isKingUnderAttack(long ownerID) {
        return false;
    }

    /**
     * Checks if there is a clear path between two positions
     * if they form a horizontal, vertical, or 45 degree diagonal line.
     * @param fromRow origin row
     * @param fromCol origin column
     * @param toRow destination row
     * @param toCol destination column
     * @return True, iff there is a clear path along the line between the two positions.
     */
    public boolean isClearPath(int fromRow, int fromCol, int toRow, int toCol, ChessModel game) {
        int deltaRow = toRow - fromRow;
        int deltaCol = toCol - fromCol;

        int rowStep = Integer.compare(deltaRow, 0);
        int colStep = Integer.compare(deltaCol, 0);

        boolean isDiagonal = Math.abs(deltaRow) == Math.abs(deltaCol);
        boolean isHorizontal = deltaRow == 0 && deltaCol != 0;
        boolean isVertical = deltaCol == 0 && deltaRow != 0;

        if (!(isDiagonal || isHorizontal || isVertical)) {
            return false;
        }

        int row = fromRow + rowStep;
        int col = fromCol + colStep;

        while (row != toRow || col != toCol) {
            if (game.getPieceAt(row, col) != null) {
                return false;
            }
            row += rowStep;
            col += colStep;
        }

        return true;
    }


    /*
    TODO: Helper method for determining if a piece can be attacked if it were at some position.
    This could probably be made as a recursive algorithm that disperses from an origin.
    It should search vertically, horizontally, and diagonally for the first pieces that can be found in those directions:
    check if those pieces are on the opposing team and could attack the origin position, return true if yes
    Check the locations where a Knight that could attack the origin may be:
    return true if there is a knight on the opposing team at one of those locations
     */
    public boolean isUnderAttack(int row, int col, long ownerID) {
        /*
        TODO: fill in code
         */
        return false;
    }


}
