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

    public boolean isValidCoordinates(int x, int y) {
        return (0 <= x && x < totalRows && 0 <= y && y < totalCols);
    }

    public boolean isValidPiece(Piece piece) {
        return (allowedPieceClass.isAssignableFrom(piece.getClass()));
    }

    public Piece getPiece(int atX, int atY) {
        if (!isValidCoordinates(atX, atY)) {
            throw new IllegalArgumentException("Invalid coordinates");
        }
        return board[atX][atY];
    }

    public void setPiece(int atX, int atY, Piece piece) {
        if (!isValidCoordinates(atX, atY)) {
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
        if (isValidCoordinates(oldX, oldY)) {
            board[oldX][oldY] = NO_PIECE;
        }
    }
}
