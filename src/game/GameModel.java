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
    private final int totalRows;
    /**
     * The total columns of the game board.
     */
    private final int totalCols;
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

    public GameModel(Piece[][] board) {
        this.board = board;
        this.totalRows = this.board.length;
        this.totalCols = this.board[0].length;
    }

    public int getTotalRows() {
        return this.totalRows;
    }

    public int getTotalCols() {
        return this.totalCols;
    }

    public Piece[][] getBoard() {
        return board.clone();
    }

    /*
    public Class<?> getAllowedPieceClass() {
        return allowedPieceClass;
    }
     */

    /**
     * Validates whether a pair of integers represent valid coordinates on the game board.
     * @param x x-coordinate
     * @param y y-coordinate
     * @return True, iff the coordinates are valid.
     */
    public boolean isValidCoordinate(int x, int y) {
        return (0 <= x && x < this.totalRows && 0 <= y && y < this.totalCols);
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
     * @param atX x-coordinate
     * @param atY y-coordinate
     * @return The piece located at (x, y).
     */
    public Piece getPieceAt(int atX, int atY) {
        if (!isValidCoordinate(atX, atY)) {
            throw new IllegalArgumentException("Invalid coordinates: " + atX + ", " + atY);
        }
        return board[atX][atY];
    }

    /**
     * Sets a piece to some location on the board.
     * @param atX x-coordinate
     * @param atY y-coordinate
     * @param piece the piece to set at the given location.
     */
    public void setPieceAt(int atX, int atY, Piece piece) {
        if (!isValidCoordinate(atX, atY)) {
            throw new IllegalArgumentException("Invalid coordinates: " + atX + ", " + atY);
        }
        board[atX][atY] = piece;
        piece.setX(atX);
        piece.setY(atY);
    }

    /**
     * Moves a piece from one location on the board to another. The piece's previous location will be set to empty.
     * @param toX x-coordinate
     * @param toY y-coordinate
     * @param piece the piece to move
     */
    public void movePiece(int toX, int toY, Piece piece) {
        int oldX = piece.getX();
        int oldY = piece.getY();
        setPieceAt(toX, toY, piece);
        if (isValidCoordinate(oldX, oldY)) {
            board[oldX][oldY] = NO_PIECE;
        }
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '—' pattern.
     * @param row row being checked
     * @param column column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getHorizontalLineLength(int row, int column, Class<?> piece) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                return getHorizontalLineLength(row-1, column, piece, true) + 1 + getHorizontalLineLength(row+1, column, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @param left recursively call left?
     * @return The length of the line, left or right from the search origin.
     */
    public int getHorizontalLineLength(int row, int column, Class<?> piece, boolean left) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                if (left) {
                    return getHorizontalLineLength(row-1, column, piece, true) + 1;
                }
                else {
                    return 1 + getHorizontalLineLength(row+1, column, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getVerticalLineLength(int row, int column, Class<?> piece) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                return getVerticalLineLength(row, column-1, piece, true) + 1 + getVerticalLineLength(row, column+1, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @param up recursively call up?
     * @return The length of the line, up or down from the search origin
     */
    public int getVerticalLineLength(int row, int column, Class<?> piece, boolean up) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                if (up) {
                    return getVerticalLineLength(row, column-1, piece, true) + 1;
                }
                else {
                    return 1 + getVerticalLineLength(row, column+1, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getForwardSlashLineLength(int row, int column, Class<?> piece) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                return getForwardSlashLineLength(row-1, column-1, piece, true) + 1 + getForwardSlashLineLength(row+1, column+1, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @param up recursively call up?
     * @return The length of the line, up or down from the search origin.
     */
    public int getForwardSlashLineLength(int row, int column, Class<?> piece, boolean up) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                if (up) {
                    return getForwardSlashLineLength(row-1, column-1, piece, true) + 1;
                }
                else {
                    return 1 + getForwardSlashLineLength(row+1, column+1, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getBackwardSlashLineLength(int row, int column, Class<?> piece) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                return getBackwardSlashLineLength(row-1, column+1, piece, true) + 1 + getBackwardSlashLineLength(row+1, column-1, piece, false);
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
     * @param column column being checked
     * @param piece piece type that is being checked
     * @param down recursively call down?
     * @return The length of the line, down or up from the search origin.
     */
    public int getBackwardSlashLineLength(int row, int column, Class<?> piece, boolean down) {
        try {
            if (getPieceAt(row, column).getClass() == piece) {
                if (down) {
                    return getBackwardSlashLineLength(row-1, column+1, piece, true) + 1;
                }
                else {
                    return 1 + getBackwardSlashLineLength(row+1, column-1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }
}
