package game.chess;

import game.GameModel;

public class ChessModel extends GameModel {
    public static final int ROWS = 8;
    public static final int COLUMNS = 8;
    public static final Class<?> PIECE_CLASS = ChessPiece.class;

    public ChessModel() {
        super(new ChessPiece[ROWS][COLUMNS]);
    }
}
