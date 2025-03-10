package game;

public abstract class Piece {
    private int x, y;
    private final char symbol;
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

    public abstract boolean isValidMovementPattern(int toX, int toY);
}
