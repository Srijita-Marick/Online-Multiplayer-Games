package game.reusable_components;

import javax.swing.*;
import java.awt.*;

public interface Piece {
    /**
     * A method used to get the symbol of a board game piece.
     * @return A piece's symbol, represented by a character.
     */
    Character getSymbol();

    /**
     * A method used to get the color of a board game piece.
     * @return A piece's color.
     */
    Color getColor();

    /**
     * A method used to get the icon of a board game piece.
     * @return A piece's image icon.
     */
    Icon getIcon();
}
