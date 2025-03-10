package game;

public abstract class GameModel {
    public static final Piece NO_PIECE = null;
    private final int totalRows;
    private final int totalCols;
    private final Piece[][] board;
    private final Class<?> allowedPieceClass;

    public GameModel(int totalRows, int totalCols, Class<?> allowedPieceClass) {
        this.totalRows = totalRows;
        this.totalCols = totalCols;
        board = new Piece[totalRows][totalCols];
        this.allowedPieceClass = allowedPieceClass;
    }

    public int getTotalRows() {
        return totalRows;
    }

    public int getTotalCols() {
        return totalCols;
    }

    public Piece[][] getBoard() {
        return board.clone();
    }

    public Class<?> getAllowedPieceClass() {
        return allowedPieceClass;
    }

    public boolean isValidCoordinate(int x, int y) {
        return (0 <= x && x < totalRows && 0 <= y && y < totalCols);
    }

    public boolean isValidPiece(Piece piece) {
        return (allowedPieceClass.isAssignableFrom(piece.getClass()));
    }

    public Piece getPiece(int atX, int atY) {
        if (!isValidCoordinate(atX, atY)) {
            throw new IllegalArgumentException("Invalid coordinates");
        }
        return board[atX][atY];
    }

    public void setPiece(int atX, int atY, Piece piece) {
        if (!isValidCoordinate(atX, atY)) {
            throw new IllegalArgumentException("Invalid coordinates");
        } else if (!isValidPiece(piece)) {
            throw new IllegalArgumentException("Invalid piece");
        }
        board[atX][atY] = piece;
        piece.setX(atX);
        piece.setY(atY);
    }

    public void movePiece(int toX, int toY, Piece piece) {
        int oldX = piece.getX();
        int oldY = piece.getY();
        setPiece(toX, toY, piece);
        if (isValidCoordinate(oldX, oldY)) {
            board[oldX][oldY] = NO_PIECE;
        }
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '—' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getHorizontalLineLength(int x, int y, Class<?> piece) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                return getHorizontalLineLength(x-1, y, piece, true) + 1 + getHorizontalLineLength(x+1, y, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This a helper method for the version of the method without parameter 'left'.
     * This version of the method only recursively calls in one direction; 'left' or 'right'.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @param left recursively call left?
     * @return The length of the line, left or right from the search origin.
     */
    public int getHorizontalLineLength(int x, int y, Class<?> piece, boolean left) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                if (left) {
                    return getHorizontalLineLength(x-1, y, piece, true) + 1;
                }
                else {
                    return 1 + getHorizontalLineLength(x+1, y, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '|' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getVerticalLineLength(int x, int y, Class<?> piece) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                return getVerticalLineLength(x, y-1, piece, true) + 1 + getVerticalLineLength(x, y+1, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This is a helper method for the version of the method without parameter 'up'.
     * This version of the method only recursively calls in one direction; 'up' or 'down'.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @param up recursively call up?
     * @return The length of the line, up or down from the search origin
     */
    public int getVerticalLineLength(int x, int y, Class<?> piece, boolean up) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                if (up) {
                    return getVerticalLineLength(x, y-1, piece, true) + 1;
                }
                else {
                    return 1 + getVerticalLineLength(x, y+1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '\' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getForwardSlashLineLength(int x, int y, Class<?> piece) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                return getForwardSlashLineLength(x-1, y-1, piece, true) + 1 + getForwardSlashLineLength(x+1, y+1, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This is a helper method for the version of this method without parameter 'up'.
     * This version of the method only recursively  calls in one direction; 'up' or 'down'.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @param up recursively call up?
     * @return The length of the line, up or down from the search origin.
     */
    public int getForwardSlashLineLength(int x, int y, Class<?> piece, boolean up) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                if (up) {
                    return getForwardSlashLineLength(x-1, y-1, piece, true) + 1;
                }
                else {
                    return 1 + getForwardSlashLineLength(x+1, y+1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '/' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @return The length of the line.
     */
    public int getBackwardSlashLineLength(int x, int y, Class<?> piece) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                return getBackwardSlashLineLength(x-1, y+1, piece, true) + 1 + getBackwardSlashLineLength(x+1, y-1, piece, false);
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }

    /**
     * This is a helper method for the version of this method without parameter 'down'.
     * This version of the method only recursively calls in one direction; 'down' or 'up'.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece type that is being checked
     * @param down recursively call down?
     * @return The length of the line, down or up from the search origin.
     */
    public int getBackwardSlashLineLength(int x, int y, Class<?> piece, boolean down) {
        try {
            if (getPiece(x, y).getClass() == piece) {
                if (down) {
                    return getBackwardSlashLineLength(x-1, y+1, piece, true) + 1;
                }
                else {
                    return 1 + getBackwardSlashLineLength(x+1, y-1, piece, false);
                }
            }
        } catch (IllegalArgumentException e) {
            return 0;
        }
        return 0;
    }
}
