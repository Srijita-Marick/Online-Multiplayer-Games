package game.reusable_components;

public abstract class Board {
    private final AbstractPiece[][] board;
    private final int rows;
    private final int cols;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.board = new AbstractPiece[rows][cols];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public AbstractPiece getPiece(int row, int col) {
        return board[row][col];
    }

    public void setPiece(int row, int col, AbstractPiece piece) {
        board[row][col] = piece;
    }
}
