package game.tic_tac_toe.pieces;

import game.reusable_components.IPiece;

import javax.swing.*;
import java.awt.*;

/**
 * This class is not currently in use. It is simply a prototype.
 */
@Deprecated
public class X implements IPiece {
    private static final Character SYMBOL = 'X';
    private static final Color COLOR = Color.BLACK;
    private static final ImageIcon ICON = new ImageIcon("resources/tic_tac_toe/x.png");

    @Override
    public Character getSymbol() {
        return SYMBOL;
    }

    @Override
    public Color getColor() {
        return COLOR;
    }

    @Override
    public Icon getIcon() {
        return ICON;
    }
}
