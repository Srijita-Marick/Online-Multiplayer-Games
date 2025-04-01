package game.chess;

import game.GameModel;

public abstract class Move {
    private final GameModel game;
    protected int startRow, startCol, endRow, endCol;
    protected ChessPiece piece;

    public Move(int startRow, int startCol, int endRow, int endCol, ChessPiece piece, GameModel game) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.endRow = endRow;
        this.endCol = endCol;
        this.piece = piece;
        this.game = game;
    }

    public abstract boolean isValid(int startRow, int startCol, int endRow, int endCol, GameModel game );

    public abstract boolean toCapture(int startRow, int startCol, int endRow, int endCol, GameModel game);

    public abstract boolean toMove(int startRow, int startCol, int endRow, int endCol, GameModel game);

}
