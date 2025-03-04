package game.tic_tac_toe;

import game.reusable_components.Piece;

import javax.swing.*;
import java.awt.*;

public enum TicTacToePieces implements Piece {
    X(
        'X',
        Color.BLACK,
        new ImageIcon("resources/tic_tac_toe/x.png", "X")
    ),
    O(
        'O',
        Color.BLACK,
        new ImageIcon("resources/tic_tac_toe/o.png", "O")
    );

    /**
     * The symbol for the piece.
     */
    private final Character symbol;
    /**
     * The color for the piece.
     */
    private final Color color;
    /**
     * The icon for the piece.
     */
    private final Icon icon;

    TicTacToePieces(Character symbol, Color color, Icon icon) {
        this.symbol = symbol;
        this.color = color;
        this.icon = icon;
    }

    @Override
    public Character getSymbol() {
        return this.symbol;
    }

    @Override
    public Color getColor() {
        return this.color;
    }

    @Override
    public Icon getIcon() {
        return this.icon;
    }
}
