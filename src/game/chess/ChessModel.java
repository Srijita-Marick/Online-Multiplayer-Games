package game.chess;

import game.GameModel;
import game.Piece;
import game.chess.pieces.*;
import game.chess.pieces.King;

import static game.chess.ChessPiece.TEAM_1;
import static game.chess.ChessPiece.TEAM_2;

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

    protected void initializePieces() {
        for (int count = 0; count < 8; count++) {
            for (int col = 0; col < COLUMNS; col++) {
                Pawn pawn = new Pawn(1, col, 'B', TEAM_2);
                blackPieceArray[count] = pawn;
                Pawn pawn2 = new Pawn(6, col, 'W', TEAM_1);
                whitePieceArray[count] = pawn;
            }
        }
        // Set the array index
        int count = 8;
        // Initialize the Rooks for both teams
        Rook wRook = new Rook(7, 0, 'W', TEAM_1);
        whitePieceArray[count] = wRook;
        Rook bRook = new Rook(0, 0, 'B', TEAM_2);
        blackPieceArray[count] = bRook;
        count++;

        Rook wRook2 = new Rook(7, 7, 'W', TEAM_1);
        whitePieceArray[count] = wRook2;
        Rook bRook2 = new Rook(0, 7, 'B', TEAM_2);
        blackPieceArray[count] = bRook2;
        count++;

        // Initialize the Knight for both teams
        Knight wKnight = new Knight(7, 1, 'W', TEAM_1);
        whitePieceArray[count] = wKnight;
        Knight bKnight = new Knight(0, 1, 'B', TEAM_2);
        blackPieceArray[count] = bKnight;
        count++;
        Knight wKnight2 = new Knight(7, 6, 'W', TEAM_1);
        whitePieceArray[count] = wKnight2;
        Knight bKnight2 = new Knight(0, 6, 'B', TEAM_2);
        blackPieceArray[count] = bKnight2;
        count++;
        // Initialize the bishops for both teams
        Bishop wBishop = new Bishop(7, 2, 'W', TEAM_1);
        whitePieceArray[count] = wBishop;
        Bishop bBishop = new Bishop(0, 2, 'B', TEAM_2);
        blackPieceArray[count] = bBishop;
        count++;

        Bishop wBishop2 = new Bishop(7, 5, 'W', TEAM_1);
        whitePieceArray[count] = wBishop2;
        Bishop bBishop2 = new Bishop(0, 5, 'B', TEAM_2);
        blackPieceArray[count] = bBishop2;
        count++;

        // Initialize the Queens for both teams
        Queen wQueen = new Queen(7, 3, 'W', TEAM_1);
        whitePieceArray[count] = wQueen;
        Queen bQueen = new Queen(0, 3, 'B', TEAM_2);
        blackPieceArray[count] = bQueen;
        count++;
        // Initialize the Kings for both teams
        King wKing = new King(7, 4, 'W', TEAM_1);
        whitePieceArray[count] = wKing;
        King bKing = new King(0, 4, 'B', TEAM_2);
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
        if (piece instanceof Bishop) {
            Bishop bishop = (Bishop) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (bishop.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        } else if (piece instanceof King) {
            King king = (King) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            boolean check = isUnderAttack(king.getRow(), king.getCol(), king.getOwnerID());
            boolean castle = Math.abs(toCol - startCol) == 2;
            if (castle) {
                //TODO perhaps exceptions is wrong
                if (startRow - toRow == 7 && piece.getOwnerID() == TEAM_1) {
                    //Check that the king hasn't moved
                    if (king.hasMove) {
                        //TODO how to check if king in check
                        if (!check) {
                            if (toCol == 6) {
                                if (getPieceAt(toRow, 7) != NO_PIECE && getPieceAt(toRow, 7).getOwnerID() != TEAM_2) {
                                    Rook rook = (Rook) getPieceAt(toRow, 7);
                                    if (!rook.hasMoved) {
                                        //TODO Logic for checking if the king is in check after the move
                                        if (!isUnderAttack(toRow, toCol, king.getOwnerID())) {
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for (int i = 1; i < rook.getCol() - king.getCol(); i++) {
                                                if (getPieceAt(toRow, startCol + i) != NO_PIECE) {
                                                    emptySquares = false;
                                                }
                                            }
                                            if (emptySquares) {
                                                movePiece(toRow, toCol, king);
                                                movePiece(toRow, toCol - 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            } else {
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            } else if (toCol == 2) {
                                if (getPieceAt(toRow, 0) != NO_PIECE && getPieceAt(toRow, 0).getOwnerID() != TEAM_2) {
                                    Rook rook = (Rook) getPieceAt(toRow, 0);
                                    if (!rook.hasMoved) {
                                        //TODO Logic for checking if the king is in check after the move
                                        if (!isUnderAttack(toRow, toCol, king.getOwnerID())) {
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for (int i = 1; i < king.getCol() - rook.getCol(); i++) {
                                                if (getPieceAt(toRow, startCol + i) != NO_PIECE) {
                                                    emptySquares = false;
                                                }
                                            }
                                            if (emptySquares) {
                                                movePiece(toRow, toCol, king);
                                                movePiece(toRow, toCol + 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            } else {
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            } else {
                                throw new IllegalArgumentException("The king cannot move two squares unless castling.");
                            }
                        } else {
                            throw new IllegalArgumentException("The king cannot castle when in check");
                        }
                    }
                } else if (startRow - toRow == 0 && piece.getOwnerID() == TEAM_2) {
                    //Check that the king hasn't moved
                    if (king.hasMove) {
                        //TODO how to check if king in check
                        if (!check) {
                            if (toCol == 6) {
                                if (getPieceAt(toRow, 7) != NO_PIECE && getPieceAt(toRow, 7).getOwnerID() != TEAM_1) {
                                    Rook rook = (Rook) getPieceAt(toRow, 7);
                                    if (!rook.hasMoved) {
                                        //TODO Logic for checking if the king is in check after the move
                                        if (!isUnderAttack(toRow, toCol, king.getOwnerID())) {
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for (int i = 1; i < rook.getCol() - king.getCol(); i++) {
                                                if (getPieceAt(toRow, startCol + i) != NO_PIECE) {
                                                    emptySquares = false;
                                                }
                                            }
                                            if (emptySquares) {
                                                movePiece(toRow, toCol, king);
                                                movePiece(toRow, toCol - 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            } else {
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            } else if (toCol == 2) {
                                if (getPieceAt(toRow, 0) != NO_PIECE && getPieceAt(toRow, 0).getOwnerID() != TEAM_1) {
                                    Rook rook = (Rook) getPieceAt(toRow, 0);
                                    if (!rook.hasMoved) {
                                        //TODO Logic for checking if the king is in check after the move
                                        if (!isUnderAttack(toRow, toCol, king.getOwnerID())) {
                                            //check that the squares are empty
                                            boolean emptySquares = true;
                                            //TODO Check this logic
                                            for (int i = 1; i < king.getCol() - rook.getCol(); i++) {
                                                if (getPieceAt(toRow, startCol + i) != NO_PIECE) {
                                                    emptySquares = false;
                                                }
                                            }
                                            if (emptySquares) {
                                                movePiece(toRow, toCol, king);
                                                movePiece(toRow, toCol + 1, rook);
                                                king.hasMove = true;
                                                rook.hasMoved = true;
                                            } else {
                                                throw new IllegalArgumentException("The king cannot castle because there is a piece in the way");
                                            }
                                        } else {
                                            throw new IllegalArgumentException("The king cannot castle since the moving to the new position " +
                                                    "puts it in check.");
                                        }
                                    } else {
                                        throw new IllegalArgumentException("The king cannot castle since the rook has moved already.");
                                    }
                                }
                            } else {
                                throw new IllegalArgumentException("The king cannot move two squares unless castling.");
                            }
                        } else {
                            throw new IllegalArgumentException("The king cannot castle when in check");
                        }
                    }

                }

            } else {
                if (king.isValid(startRow, startCol, toRow, toCol, this)) {
                    super.movePiece(toRow, toCol, piece);
                }
            }
        } else if (piece instanceof Knight) {
            Knight knight = (Knight) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (knight.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        } else if (piece instanceof Pawn) {
            Pawn pawn = (Pawn) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (pawn.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        } else if (piece instanceof Queen) {
            Queen queen = (Queen) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (queen.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        } else if (piece instanceof Rook) {
            Rook rook = (Rook) piece;
            int startCol = piece.getCol();
            int startRow = piece.getRow();
            if (rook.isValid(startRow, startCol, toRow, toCol, this)) {
                super.movePiece(toRow, toCol, piece);
            }
        } else {
            System.out.print("error in 'ChessModel.java' ");
        }
    }
    public boolean squareUnderAttack(int row, int col, long otherPlayer){
        //make ls
        if (otherPlayer == 1){
            for (int i = 0; i < whitePieceArray.length; i++) {
                if (whitePieceArray[i] != null){
                    //if whitePieceArray == king
                        //if king isval to move to x, y\
                            //add to ls
                }
            }
            //comp ele of ls to row, col
        }
        return false;
    }



    /**
     * Checks if there is a clear path between two positions
     * if they form a horizontal, vertical, or 45 degree diagonal line.
     *
     * @param fromRow origin row
     * @param fromCol origin column
     * @param toRow   destination row
     * @param toCol   destination column
     * @return True, iff there is a clear path along the line between the two positions.
     */
    public boolean isClearPath(int fromRow, int fromCol, int toRow, int toCol, ChessModel game) {
        int deltaRow = toRow - fromRow;
        int deltaCol = toCol - fromCol;

        int rowStep = Integer.compare(deltaRow, 0);//talk about this
        int colStep = Integer.compare(deltaCol, 0);

        boolean isDiagonal = Math.abs(deltaRow) == Math.abs(deltaCol);
        boolean isHorizontal = deltaRow == 0 && deltaCol != 0;
        boolean isVertical = deltaCol == 0 && deltaRow != 0;

        if (!(isDiagonal || isHorizontal || isVertical)) {
            return false;
        }

        int row = fromRow + rowStep;
        int col = fromCol + colStep;

        while (row != toRow || col != toCol) {//does this ever run //talk about this
            ChessPiece piece = (ChessPiece) game.getPieceAt(row, col);
            // If there is a piece and it's not the King, the path is blocked
            if (piece != null && !(piece instanceof King)) {
                return false;
            }
            row += rowStep;
            col += colStep;
        }
        return true;
    }

    public boolean isStalemate() {
        if (isTeamInStalemate(whitePieceArray, TEAM_1)) {
            return true;
        }

        if (isTeamInStalemate(blackPieceArray, TEAM_2)) {
            return true;
        }

        return false;
    }

    private boolean isTeamInStalemate(ChessPiece[] teamPieces, long teamOwnerID) {
        int whiteOtherPieceCount = 0;
        int blackOtherPieceCount = 0;
        for (ChessPiece piece : whitePieceArray) {
            if (!(piece == NO_PIECE)) {
                if (!(piece instanceof King)){
                    whiteOtherPieceCount++;
                }
            }
        }

        for (ChessPiece piece : blackPieceArray) {
            if (!(piece == NO_PIECE)) {
                if (!(piece instanceof King)){
                    blackOtherPieceCount++;
                }
            }
        }
        if (whiteOtherPieceCount == 0 && blackOtherPieceCount == 0){
            return true;
        }
        ChessPiece king = null;//talk about this
        for (ChessPiece piece : teamPieces) {
            if (piece instanceof King) {
                king = piece;
                break;
            }
        }

        if (king == null) {
            return false;
        }
        int kingRow = king.getCol();
        int kingCol = king.getRow();
        if (isUnderAttack(kingRow, kingCol, teamOwnerID)) {
            return false;
        }

        for (ChessPiece piece : teamPieces) {
            if (piece == null) {
                continue;
            }
            int row = piece.getRow();
            int col = piece.getCol();

            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLUMNS; c++) {
                    if (piece.isValid(row, col, r, c, this)) {
                        if (piece instanceof King && ! isUnderAttack(kingRow, kingCol, teamOwnerID)) {
                            continue;
                        }
                        return false;
                    }
                }
            }
        }
        return true; //no valid move found, then stalemate
    }



    /*
    TODO: Helper method for determining if a piece can be attacked if it were at some position.
    This could probably be made as a recursive algorithm that disperses from an origin.
    It should search vertically, horizontally, and diagonally for the first pieces that can be found in those directions:
    check if those pieces are on the opposing team and could attack the origin position, return true if yes
    Check the locations where a Knight that could attack the origin may be:
    return true if there is a knight on the opposing team at one of those locations
     */



    public boolean isCheckmate(long ownerID) {
        ChessPiece[] ourPieces;
        if (TEAM_1 == ownerID) {
            ourPieces =  whitePieceArray;
        }else {
            ourPieces = blackPieceArray;

        }

        ChessPiece king = null;//talk about this
        for (ChessPiece piece : ourPieces) {
            if (piece instanceof King) {
                king = piece;
                break;
            }
        }
        if (king == null || !isKingUnderAttack(ownerID)) {
            return false;
        }

        //checking if the king and run away
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                int newRow = king.getRow() + i;
                int newCol = king.getCol() + j;

                if (isValidCoordinate(newRow, newCol)) {
                    ChessPiece target = (ChessPiece) getPieceAt(newRow, newCol);
                    if (target == null || target.getOwnerID() != ownerID) {
                        if (!isUnderAttack(newRow, newCol, ownerID)) {
                            return false;
                        }
                    }
                }
            }
        }
        //check if something can block or take
        for (ChessPiece piece : ourPieces) {
            if (piece == null || piece instanceof King) {
                continue;
            }
            int fromRow = piece.getRow();
            int fromCol = piece.getCol();

            for (int row = 0; row < ROWS; row++) {
                for (int col = 0; col < COLUMNS; col++) {
                    if (piece.isValid(fromRow, fromCol, row, col, this)) {
                        ChessPiece captured = (ChessPiece) getPieceAt(row, col);//talk about this
                        movePiece(row, col, piece);

                        boolean kingSafe = !isUnderAttack(king.getRow(), king.getCol(), ownerID);

                        movePiece(fromRow, fromCol, piece);
                        movePiece(row, col, captured);

                        if (kingSafe) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean isKingUnderAttack(long ownerID) {
        ChessPiece[] ourPieces;
        if (TEAM_1 == ownerID) {
            ourPieces =  whitePieceArray;
        }else {
            ourPieces = blackPieceArray;
        }


        int kingRow = -1;
        int kingCol = -1;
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


        return isUnderAttack(kingRow, kingCol, ownerID);
    }

    /**
     * Checks if a location is under attack.
     * @param row row position
     * @param col column position
     * @param ownerID ID of team which would be defending
     * @return True, iff a piece belonging to the defending ID would be able to be attacked at that position.
     */
    public boolean isUnderAttack(int row, int col, long ownerID) {
        ChessPiece[] opponentPieces;
        if (TEAM_1 == ownerID) {
            opponentPieces =  whitePieceArray;
        }else {
            opponentPieces = blackPieceArray;
        }

        for (ChessPiece piece : opponentPieces) {
            if (piece == null) {
                continue;
            }
            if (piece instanceof King) {
                continue;
            }

            if (piece.isValid(piece.getRow(), piece.getCol(), row, col, this)) {
                return true;
            }
        }
        return false;
    }

    public boolean isDraw() {//talk about this
        //offer a draw
        //3 move rep same piece
        //50 moves without capture or pawn move
        //if checkmate is impossible
            //a team must at least
            //2bishops
            //1rook
            //queen
            //1pawn
            //3knight
            //1bishop and 1knight
        int whiteKingCount = 0;
        int blackKingCount = 0;
        int whiteMinorPieceCount = 0;
        int blackMinorPieceCount = 0;

        for (ChessPiece piece : whitePieceArray) {
            if (piece instanceof King) {
                whiteKingCount++;
            } else if (piece instanceof Bishop || piece instanceof Knight) {//what about rooks and queens
                whiteMinorPieceCount++;
            }
        }

        for (ChessPiece piece : blackPieceArray) {
            if (piece instanceof King) {
                blackKingCount++;
            } else if (piece instanceof Bishop || piece instanceof Knight) {
                blackMinorPieceCount++;
            }
        }

        if (whiteKingCount == 1 && blackKingCount == 1) {//what
            if ((whiteMinorPieceCount == 0 && blackMinorPieceCount == 0) ||
                    (whiteMinorPieceCount == 1 && blackMinorPieceCount == 1)) { //what if we both have 1 rook
                return true;
            }
        }

        return false;
    }


    //im not sure if this is the correct way of doing this but i really need a method like this
    public long getOpponentOwnerID(long ownerID) {
        if (ownerID == TEAM_1) {
            return TEAM_2;
        } else if (ownerID == TEAM_2) {
            return TEAM_1;
        }
        return -1;
    }


}

