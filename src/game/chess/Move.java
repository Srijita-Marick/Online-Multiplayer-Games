package game.chess;

public abstract class Move {
    protected int startRow, startCol, endRow, endCol;
    protected ChessPiece piece;

    public Move(int startRow, int startCol, int endRow, int endCol, ChessPiece piece) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.endRow = endRow;
        this.endCol = endCol;
        this.piece = piece;
    }

    public boolean isValid() {
        return startRow >= 0 && startCol >= 0 && endRow >= 0 && endCol >= 0;
    }

    public abstract boolean toMove(int toRow, int toCol, GameModel game);
}
