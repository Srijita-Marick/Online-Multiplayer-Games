package game;

/**
 * An abstract class for board game pieces.
 */
public abstract class Piece {
    /**
     * The current x-coordinate of the piece.
     */
    private int x;
    /**
     * The current y-coordinate of the piece.
     */
    private int y;
    /**
     * The piece's character symbol.
     */
    private final char symbol;
    /**
     * The ID of the player who this piece belongs to.
     */
    private final long ownerID;

    public Piece(int x, int y, char symbol, long ownerID) {
        this.x = x;
        this.y = y;
        this.symbol = symbol;
        this.ownerID = ownerID;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public char getSymbol() {
        return symbol;
    }

    public long getOwnerID() {
        return ownerID;
    }

    /**
     * A method for validating if a piece is capable of moving in a particular way.
     * @param toX The x-coordinate of the desired location for the piece.
     * @param toY The y-coordinate of the desired location for the piece.
     * @return True, iff the piece's change in position would adhere to its defined movement.
     */
    public abstract boolean isValidMovementPattern(int toX, int toY);
}
