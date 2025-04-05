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

            }
        }
    }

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
            Bishop Bishop = (Bishop) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (Bishop.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof King){
            King King = (King) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            boolean castle = Math.abs(toCol - startCol) == 2;
            if (castle){
                if (startRow - toRow == 0){ // this will work no matter if the board is flipped
                    //move the rook and king here
                }
            }else{
                if (King.isValid(startRow, startCol, toRow, toCol, this)){
                    super.movePiece(toRow, toCol, piece);
                }
            }
        }
        else if (piece instanceof Knight){
            Knight Knight = (Knight) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (Knight.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof Pawn){
            Pawn Pawn = (Pawn) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (Pawn.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof Queen){
            Queen Queen = (Queen) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (Queen.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else if (piece instanceof Rook){
            Rook Rook = (Rook) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (Rook.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        }
        else {
            System.out.print("error in 'ChessModel.java' ");
        }
    }


    public boolean isKingUnderAttack(long ownerID) {
        ChessPiece[] ourPieces = (whitePieceArray[0] != null && whitePieceArray[0].getOwnerID() == ownerID)
                ? whitePieceArray
                : blackPieceArray;

        ChessPiece[] opponentPieces = (ourPieces == whitePieceArray) ? blackPieceArray : whitePieceArray;

        int kingRow = -1, kingCol = -1;
        for (ChessPiece piece : ourPieces) {
            if (piece instanceof King) {
                kingRow = piece.getRow();
                kingCol = piece.getCol();
                break;
            }
        }

        if (kingRow == -1 || kingCol == -1) {
            System.err.println("King not found for ownerID: " + ownerID);
            return false;
        }

        for (ChessPiece piece : opponentPieces) {
            if (piece != null && piece.isValid(piece.getRow(), piece.getCol(), kingRow, kingCol, this)) {
                return true;
            }
        }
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

    public boolean isStalemate(long ownerID) {
        ChessPiece[] ourPieces = (whitePieceArray[0] != null && whitePieceArray[0].getOwnerID() == ownerID)
                ? whitePieceArray
                : blackPieceArray;

        ChessPiece[] opponentPieces = (ourPieces == whitePieceArray) ? blackPieceArray : whitePieceArray;

        int totalPieces = 0;
        int minorPieces = 0;

        for (ChessPiece piece : whitePieceArray) {
            if (piece != null) {
                totalPieces++;
                if (piece instanceof Knight || piece instanceof Bishop) {
                    minorPieces++;
                } else if (!(piece instanceof King)) {
                    minorPieces = Integer.MAX_VALUE;
                }
            }
        }

        for (ChessPiece piece : blackPieceArray) {
            if (piece != null) {
                totalPieces++;
                if (piece instanceof Knight || piece instanceof Bishop) {
                    minorPieces++;
                } else if (!(piece instanceof King)) {
                    minorPieces = Integer.MAX_VALUE;
                }
            }
        }

        if (totalPieces <= 4 && minorPieces <= 2) {
            return true;
        }

        for (ChessPiece piece : ourPieces) {
            if (piece == null) continue;
            int row = piece.getRow();
            int col = piece.getCol();
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLUMNS; c++) {
                    if (piece.isValid(row, col, r, c, this)) {
                        if (piece instanceof King && isUnderAttack(r, c, ownerID)) {
                            continue;
                        }
                        return false;
                    }
                }
            }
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
        ChessPiece[] opponentPieces = (whitePieceArray[0] != null && whitePieceArray[0].getOwnerID() == ownerID)
                ? blackPieceArray
                : whitePieceArray;

        for (ChessPiece piece : opponentPieces) {
            if (piece == null) continue;

            if (!(piece instanceof King)) {
                if (piece.isValid(piece.getRow(), piece.getCol(), row, col, this)) {
                    return true;
                }
            } else {
                int kingRow = piece.getRow();
                int kingCol = piece.getCol();
                if (Math.abs(kingRow - row) <= 1 && Math.abs(kingCol - col) <= 1) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isCheckmate(long ownerID) {
        ChessPiece[] ourPieces = (whitePieceArray[0] != null && whitePieceArray[0].getOwnerID() == ownerID) ? whitePieceArray : blackPieceArray;
        ChessPiece king = null;

        for (ChessPiece piece : ourPieces) {
            if (piece instanceof King) {
                king = piece;
                break;
            }
        }

        if (king == null) {
            return false;
        }

        if (!isUnderAttack(king.getRow(), king.getCol(), ownerID)) {
            return false;
        }

        boolean kingHasValidMove = false;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) continue;
                int newRow = king.getRow() + i;
                int newCol = king.getCol() + j;

                if (newRow >= 0 && newRow < ROWS && newCol >= 0 && newCol < COLUMNS) {
                    if (getPieceAt(newRow, newCol) == null || getPieceAt(newRow, newCol).getOwnerID() == ownerID) {
                        if (!isUnderAttack(newRow, newCol, ownerID)) {
                            kingHasValidMove = true;
                            break;
                        }
                    }
                }
            }
            if (kingHasValidMove) {
                break;
            }
        }

        if (kingHasValidMove) {
            return false;
        }

        for (ChessPiece piece : ourPieces) {
            if (piece == null) continue;
            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLUMNS; col++) {
                    if (piece instanceof King) continue;
                    if (piece.isValid(piece.getRow(), piece.getCol(), row, col, this)) {
                        ChessPiece tempPiece = (ChessPiece) getPieceAt(row, col);
                        setPieceAt(row, col, piece);
                        setPieceAt(piece.getRow(), piece.getCol(), null);
                        if (!isUnderAttack(king.getRow(), king.getCol(), ownerID)) {
                            setPieceAt(piece.getRow(), piece.getCol(), piece);
                            setPieceAt(row, col, tempPiece);
                            return false;
                        }
                        setPieceAt(piece.getRow(), piece.getCol(), piece);
                        setPieceAt(row, col, tempPiece);
                    }
                }
            }
        }

        return true;
    }

}
