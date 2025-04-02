package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicRadioButtonMenuItemUI;
import javax.swing.plaf.synth.SynthToggleButtonUI;
import java.awt.*;

public class ChessScene extends GameScene {

    enum ChessPieces {
        EMPTY(-1),
        W_PAWN(0),
        W_ROOK(1),
        W_HORSE(2),
        W_BISHOP(3),
        W_KING(4),
        W_QUEEN(5),
        B_PAWN(6),
        B_ROOK(7),
        B_HORSE(8),
        B_BISHOP(9),
        B_KING(10),
        B_QUEEN(11);

        private final int value;

        ChessPieces(int value) {
            this.value = value;
        }
    }

    private JPanel chessPanel;
    private JPanel chessBoard;
    private JPanel roundBorder;
    private final int BOARD_LENGTH = 8;
    private final int SQUARE_SIZE;
    private JButton[][] grid = new JButton[BOARD_LENGTH][BOARD_LENGTH];
    private final ImageIcon[] SPRITES;
    private Boolean pieceSelected = false;
    private int[] selectedXY;
    private final int[][] START_BOARD = {
            {7, 8, 9, 11, 10, 9, 8, 7},
            {6, 6, 6, 6, 6, 6, 6, 6},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {1, 2, 3, 5, 4, 3, 2, 1},
    };

    ChessScene(Window window) {
        super(window);

        SQUARE_SIZE = window.getHeight()/(BOARD_LENGTH + 1);
        SPRITES = initSprites();
        Dimension gridSize = new Dimension(SQUARE_SIZE*BOARD_LENGTH - SIDE_BORDER*2, SQUARE_SIZE*BOARD_LENGTH - SIDE_BORDER*2);

        chessPanel = new JPanel(new GridBagLayout());
        chessBoard = new JPanel(new GridLayout(BOARD_LENGTH, BOARD_LENGTH));
        roundBorder = new JPanel(new GridLayout(1, 1));

        chessPanel.setBackground(CustomColor.BLUE_2);
        chessPanel.setMaximumSize(gridSize);
        chessPanel.setBorder(BorderFactory.createLineBorder(chessPanel.getBackground(), SIDE_BORDER));

        chessBoard.setBackground(CustomColor.DARK_BLUE_1);
        chessBoard.setMaximumSize(gridSize);
        chessBoard.setMinimumSize(gridSize);

        roundBorder.setMinimumSize(gridSize);
        roundBorder.setMaximumSize(gridSize);
        roundBorder.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 15, true));
        roundBorder.setBackground(null);

        initGrid();
        makeBoard();

        roundBorder.add(chessBoard);
        chessPanel.add(roundBorder);
        game1.add(chessPanel);
    }

    /**
     * Initialize grid of buttons
     */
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
                if ((i + j) % 2 == 0) grid[i][j].setBackground(CustomColor.WHITE_2);
                else grid[i][j].setBackground(CustomColor.BLUE_2);
                int finalI = i; int finalJ = j;
                grid[i][j].addActionListener(e -> pieceClick(finalI, finalJ));
                chessBoard.add(grid[i][j]);
            }
        }
    }

    /**
     * moves pieces
     * @param i Y location of click
     * @param j X location of click
     */
    private void pieceClick(int i, int j) {
        if (pieceSelected) {
            if (i != selectedXY[0] || j != selectedXY[1]) {
                // TODO add legal move logic
                grid[i][j].setIcon(grid[selectedXY[0]][selectedXY[1]].getIcon());
                grid[selectedXY[0]][selectedXY[1]].setIcon(null);
            }

            if ((selectedXY[0] + selectedXY[1]) % 2 == 0) grid[selectedXY[0]][selectedXY[1]].setBackground(CustomColor.WHITE_2);
            else grid[selectedXY[0]][selectedXY[1]].setBackground(CustomColor.BLUE_2);
            pieceSelected = false;
        } else {
            selectedXY = new int[]{i, j};

            if (grid[i][j].getIcon() != null) {
                /*
                if ((i + j) % 2 == 0) grid[i][j].setBackground(CustomColor.BLUE_1);
                else grid[i][j].setBackground(CustomColor.BLUE_1);
                 */
                grid[i][j].setBackground(CustomColor.BLUE_1);
                pieceSelected = true;
            }
        }
    }

    /**
     * Initialize sprites
     * @return all the chess sprites
     */
    private ImageIcon[] initSprites() {
        String[] fileNames = {
                "WhitePawn", "WhiteRook", "WhiteHorse", "WhiteBishop", "TempWhiteKing","TempWhiteQueen",
                "BlackPawn", "BlackRook", "BlackHorse", "BlackBishop", "TempBlackKing","TempBlackQueen"
        };
        ImageIcon[] sprites = new ImageIcon[12];
        for (int i = 0; i < sprites.length; i++) {
            sprites[i] = new ImageIcon(new ImageIcon("resources/chess/" + fileNames[i] + ".png").getImage().getScaledInstance(SQUARE_SIZE - 15, SQUARE_SIZE - 15, Image.SCALE_SMOOTH));
        }
        return sprites;
    }

    /**
     * Makes Board bassed off START_BOARD
     * Can be made to work with an input board
     */
    private void makeBoard() {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                if (START_BOARD[i][j] >= 0) {
                    grid[i][j].setIcon((SPRITES[START_BOARD[i][j]]));
                } else {
                    grid[i][j].setIcon(null);
                }
            }
        }
    }

}
