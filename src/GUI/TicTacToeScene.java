package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class TicTacToeScene extends GameScene {

    private JPanel ticTacToePanel;
    private JPanel roundBorder;
    private JPanel ticTacToeBoard;
    private final int BOARD_LENGTH = 3;
    private final int SQUARE_SIZE;
    private final ImageIcon[] SPRITES;
    private JButton[][] grid = new JButton[BOARD_LENGTH][BOARD_LENGTH];

    private boolean alternate = true;

    public TicTacToeScene(Window window) {
        super(window);
        SQUARE_SIZE = window.getHeight()/(BOARD_LENGTH + 1);
        SPRITES = initSprites();

        ticTacToePanel = new JPanel(new BorderLayout());
        ticTacToeBoard = new JPanel(new GridLayout(BOARD_LENGTH, BOARD_LENGTH, 10, 10));
        roundBorder = new JPanel(new GridLayout(1, 1)) {
            // Square magic
            @Override
            public void doLayout() {
                int size = Math.min(getWidth(), getHeight());
                setSize(size, size);
                setLocation((getParent().getWidth() - size) / 2, (getParent().getHeight() - size) / 2);
                super.doLayout();
            }
        };

        ticTacToePanel.setBackground(CustomColor.BLUE_2);
        ticTacToePanel.setBorder(BorderFactory.createLineBorder(ticTacToePanel.getBackground(), SIDE_BORDER));

        ticTacToeBoard.setBackground(CustomColor.DARK_BLUE_1);

        roundBorder.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 15, true));
        roundBorder.setBackground(null);

        initGrid();
        roundBorder.add(ticTacToeBoard);
        ticTacToePanel.add(roundBorder, BorderLayout.CENTER);
        game.add(ticTacToePanel, BorderLayout.CENTER);
    }

    private void initGrid() {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                grid[i][j] = new JButton();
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
        if (alternate) {
            grid[i][j].setIcon(SPRITES[0]);
            alternate = false;
        } else {
            grid[i][j].setIcon(SPRITES[1]);
            alternate = true;
        }
    }

    private ImageIcon[] initSprites() {
        String[] fileNames = {
                "star", "shell"
        };
        ImageIcon[] sprites = new ImageIcon[2];
        for (int i = 0; i < sprites.length; i++) {
            sprites[i] = new ImageIcon(new ImageIcon("resources/tic_tac_toe/" + fileNames[i] + ".png").getImage().getScaledInstance(SQUARE_SIZE - 15, SQUARE_SIZE - 15, Image.SCALE_SMOOTH));
        }
        return sprites;
    }
}