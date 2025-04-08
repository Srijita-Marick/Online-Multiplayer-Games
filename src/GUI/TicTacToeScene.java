package GUI;

import game.Piece;
import game.tic_tac_toe.TicTacToePiece;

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

    private boolean alternate = true;

    public TicTacToeScene() {
        super();
        SQUARE_SIZE = this.getHeight()/(BOARD_LENGTH + 1);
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

        roundBorder.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 5, true));
        roundBorder.setBackground(null);

        initGrid();
        roundBorder.add(ticTacToeBoard);
        ticTacToePanel.add(roundBorder, BorderLayout.CENTER);
        game.add(ticTacToePanel, BorderLayout.CENTER);
    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void assignImages() {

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

    private void updateBoard(int[][] board) {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                if (board[i][j] >= 0) {
                    grid[i][j].setIcon((SPRITES[board[i][j]]));
                } else {
                    grid[i][j].setIcon(null);
                }
            }
        }
    }

    /**
     * Should convert Piece[][] to int[][]
     * Needs to be tested
     * @param board the board in a Piece[][]
     * @return the board in an int[][]
     */
    private int[][] boardConvert(Piece[][] board) {
        int[][] intBoard = new int[BOARD_LENGTH][BOARD_LENGTH];
        for (Piece[] i : board) {
            for (Piece j : i) {
                switch (j.getSymbol()) {
                    case TicTacToePiece.SYMBOL_X:
                        intBoard[j.getRow()][j.getCol()] = 0;
                        break;
                    case TicTacToePiece.SYMBOL_O:
                        intBoard[j.getRow()][j.getCol()] = 1;
                        break;
                }
            }
        }
        return intBoard;
    }
}