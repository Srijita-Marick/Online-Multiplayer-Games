package GUI;

import javax.swing.*;
import java.awt.*;

public class TicTacToeScene extends GameScene {

    private JPanel ticTacToePanel;
    private JPanel roundBorder;
    private JPanel ticTacToeBoard;
    private final int BOARD_LENGTH = 3;
    private final int SQUARE_SIZE;
    private final ImageIcon[] SPRITES;
    private JButton[][] grid = new JButton[BOARD_LENGTH][BOARD_LENGTH];

    public TicTacToeScene(Window window) {
        super(window);
        SQUARE_SIZE = window.getHeight()/(BOARD_LENGTH + 1);
        SPRITES = initSprites();
        Dimension gridSize = new Dimension(SQUARE_SIZE*BOARD_LENGTH - SIDE_BORDER*2, SQUARE_SIZE*BOARD_LENGTH - SIDE_BORDER*2);

        ticTacToePanel = new JPanel(new GridBagLayout());
        ticTacToeBoard = new JPanel(new GridLayout(BOARD_LENGTH, BOARD_LENGTH));
        roundBorder = new JPanel(new GridLayout(1, 1));

        ticTacToePanel.setBackground(CustomColor.BLUE_2);
        ticTacToePanel.setMaximumSize(gridSize);
        ticTacToePanel.setBorder(BorderFactory.createLineBorder(ticTacToePanel.getBackground(), SIDE_BORDER));

        ticTacToeBoard.setBackground(CustomColor.DARK_BLUE_1);

        roundBorder.setMinimumSize(gridSize);
        roundBorder.setMaximumSize(gridSize);
        roundBorder.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 15, true));
        roundBorder.setBackground(null);

        initGrid();
        roundBorder.add(ticTacToeBoard);
        ticTacToePanel.add(roundBorder);
        game1.add(ticTacToePanel);
    }

    private void initGrid() {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                // TODO make button less like a button, no click feedback and no gradient
                grid[i][j] = new JButton();
                grid[i][j].setPreferredSize(new Dimension(SQUARE_SIZE, SQUARE_SIZE));
                grid[i][j].setFocusable(false);
                grid[i][j].setRolloverEnabled(false);
                grid[i][j].setFocusPainted(false);
                grid[i][j].setBorder(null);
                grid[i][j].setBackground(CustomColor.WHITE_2);
                int finalI = i; int finalJ = j;
                grid[i][j].addActionListener(e -> pieceClick(finalI, finalJ));
                ticTacToeBoard.add(grid[i][j]);
            }
        }
    }

    private void pieceClick(int i, int j) {
        grid[i][j].setIcon(SPRITES[0]);
    }

    private ImageIcon[] initSprites() {
        String[] fileNames = {
                "x.png", "o.png"
        };
        ImageIcon[] sprites = new ImageIcon[2];
        for (int i = 0; i < sprites.length; i++) {
            sprites[i] = new ImageIcon(new ImageIcon("resources/tic_tac_toe/" + fileNames[i] + ".png").getImage().getScaledInstance(SQUARE_SIZE - 15, SQUARE_SIZE - 15, Image.SCALE_SMOOTH));
        }
        return sprites;
    }
}