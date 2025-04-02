package game;

/**
 * A class for modelling game data. Stores game data and methods for interacting with that data.
 */
public abstract class GameModel {
    /**
     * A variable representing what no piece in the board is defined as.
     */
    public static final Piece NO_PIECE = null;
    /**
     * The total rows of the game board.
     */
    /*
    private final int totalRows;
     */
    /**
     * The total columns of the game board.
     */
    /*
    private final int totalCols;
     */
    /**
     * A two-dimensional array of pieces which represents the game board
     */
    protected final Piece[][] board;
    /**
     * The type of pieces that are allowed in this game.
     */
    /*
    private final Class<?> allowedPieceClass;
     */

    /**
     * Abstract game model constructor.
     * @param board the 2D array of pieces that this game model should work with.
     */
    public GameModel(Piece[][] board) {
        this.board = board;
//        this.totalRows = this.board.length;
//        this.totalCols = this.board[0].length;
    }

    /*
    public int getTotalRows() {
        return this.totalRows;
    }

    public int getTotalCols() {
        return this.totalCols;
    }
     */

    public Piece[][] getBoard() {
        return board.clone();
    }

    /*
    public Class<?> getAllowedPieceClass() {
        return allowedPieceClass;
    }
     */

    /**
     * Validates whether a pair of integers represent a valid position on the game board.
     * @param row row position
     * @param col column position
     * @return True, iff the coordinates are valid.
     */
    public boolean isValidCoordinate(int row, int col) {
        return (0 <= row && row < this.board.length && 0 <= col && col < this.board[row].length);
    }

    /**
     * Validates whether a piece is allowed in this game.
     * @param piece the piece being validated
     * @return True, iff the type of piece is allowed in this game.
     */
    /*
    public boolean isValidPiece(Piece piece) {
        return (allowedPieceClass.isAssignableFrom(piece.getClass()));
    }
     */

    /**
     * Gets the piece located at a position on the board.
     * @param atRow row position
     * @param atCol column position
     * @return The piece located at (x, y).
     */
    public Piece getPieceAt(int atRow, int atCol) {
        if (!isValidCoordinate(atRow, atCol)) {
            throw new IllegalArgumentException("Invalid coordinates: " + atRow + ", " + atCol);
        }
        return board[atRow][atCol];
    }

    /**
     * Sets a piece to some location on the board.
     * @param atRow row position
     * @param atCol column position
     * @param piece the piece to set at the given location.
     */
    public void setPieceAt(int atRow, int atCol, Piece piece) {
        if (!isValidCoordinate(atRow, atCol)) {
            throw new IllegalArgumentException("Invalid position: " + atRow + ", " + atCol);
        }
        board[atRow][atCol] = piece;
        piece.setRow(atRow);
        piece.setCol(atCol);
    }

    /**
     * Places a piece at some position on the board.
     * <p></p>
     * This is just a wrapper for the setPieceAt() method.
     * @param atRow row position
     * @param atCol column position
     * @param piece the piece to set at the given location.
     */
    public void placePiece(int atRow, int atCol, Piece piece) {
        setPieceAt(atRow, atCol, piece);
    }

    /**
     * Moves a piece from one location on the board to another.
     * @post The piece's previous location will be set to empty.
     * @param toRow row position
     * @param toCol column position
     * @param piece the piece to move
     */
    public void movePiece(int toRow, int toCol, Piece piece) {
        int oldRow = piece.getRow();
        int oldCol = piece.getCol();
        setPieceAt(toRow, toCol, piece);
        if (isValidCoordinate(oldRow, oldCol)) {
            board[oldRow][oldCol] = NO_PIECE;
        }
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '—' pattern.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getHorizontalLineLength(int row, int col, Class<?> piece) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                return getHorizontalLineLength(row, col-1, piece, true) + 1 + getHorizontalLineLength(row, col+1, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This a helper method for the version of the method without parameter 'left'.
     * This version of the method only recursively calls in one direction; 'left' or 'right'.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @param left recursively call left?
     * @return The length of the line, left or right from the search origin.
     */
    public int getHorizontalLineLength(int row, int col, Class<?> piece, boolean left) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                if (left) {
                    return getHorizontalLineLength(row, col-1, piece, true) + 1;
                }
                else {
                    return 1 + getHorizontalLineLength(row, col+1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '|' pattern.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getVerticalLineLength(int row, int col, Class<?> piece) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                return getVerticalLineLength(row-1, col, piece, true) + 1 + getVerticalLineLength(row+1, col, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This is a helper method for the version of the method without parameter 'up'.
     * This version of the method only recursively calls in one direction; 'up' or 'down'.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @param up recursively call up?
     * @return The length of the line, up or down from the search origin
     */
    public int getVerticalLineLength(int row, int col, Class<?> piece, boolean up) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                if (up) {
                    return getVerticalLineLength(row-1, col, piece, true) + 1;
                }
                else {
                    return 1 + getVerticalLineLength(row+1, col, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '\' pattern.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getForwardSlashLineLength(int row, int col, Class<?> piece) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                return getForwardSlashLineLength(row-1, col-1, piece, true) + 1 + getForwardSlashLineLength(row+1, col+1, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This is a helper method for the version of this method without parameter 'up'.
     * This version of the method only recursively  calls in one direction; 'up' or 'down'.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @param up recursively call up?
     * @return The length of the line, up or down from the search origin.
     */
    public int getForwardSlashLineLength(int row, int col, Class<?> piece, boolean up) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                if (up) {
                    return getForwardSlashLineLength(row-1, col-1, piece, true) + 1;
                }
                else {
                    return 1 + getForwardSlashLineLength(row+1, col+1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '/' pattern.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getBackwardSlashLineLength(int row, int col, Class<?> piece) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                return getBackwardSlashLineLength(row+1, col-1, piece, true) + 1 + getBackwardSlashLineLength(row-1, col+1, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This is a helper method for the version of this method without parameter 'down'.
     * This version of the method only recursively calls in one direction; 'down' or 'up'.
     * @param row row being checked
     * @param col column being checked
     * @param piece piece type that is being checked
     * @param down recursively call down?
     * @return The length of the line, down or up from the search origin.
     */
    public int getBackwardSlashLineLength(int row, int col, Class<?> piece, boolean down) {
        try {
            if (getPieceAt(row, col).getClass() == piece) {
                if (down) {
                    return getBackwardSlashLineLength(row+1, col-1, piece, true) + 1;
                }
                else {
                    return 1 + getBackwardSlashLineLength(row-1, col+1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    public abstract boolean isKingUnderAttack(long ownerID);
}
