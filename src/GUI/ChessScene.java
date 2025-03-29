package GUI;

import javax.swing.*;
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
    private final int BOARD_LENGTH = 8;
    private final int SQUARE_SIZE = 150;
    private JButton[][] grid = new JButton[BOARD_LENGTH][BOARD_LENGTH];
    private ImageIcon[] sprites = initSprites();
    private Boolean pieceSelected = false;
    private int[] selectedXY;
    private final int[][] START_BOARD = {
            {7, 8, 9, 0, 0, 9, 8, 7},
            {6, 6, 6, 6, 6, 6, 6, 6},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {-1, -1, -1, -1, -1, -1, -1, -1},
            {0, 0, 0, 0, 0, 0, 0, 0},
            {1, 2, 3, 0, 0, 3, 2, 1},
    };

    ChessScene(Window window) {
        super(window);

        chessPanel.setLayout(new GridBagLayout());

        chessBoard.setLayout(new GridLayout(BOARD_LENGTH, BOARD_LENGTH));
        Dimension gridSize = new Dimension(SQUARE_SIZE*BOARD_LENGTH, SQUARE_SIZE*BOARD_LENGTH);
        chessBoard.setMinimumSize(gridSize);
        chessBoard.setMaximumSize(gridSize);
        chessBoard.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 10));

        initGrid();
        makeBoard();

        game.add(chessPanel);
    }

    /**
     * Initialize grid of buttons
     */
    private void initGrid() {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                grid[i][j] = new JButton();
                grid[i][j].setPreferredSize(new Dimension(SQUARE_SIZE, SQUARE_SIZE));
                grid[i][j].setFocusable(false);
                grid[i][j].setRolloverEnabled(false);
                grid[i][j].setFocusPainted(false);
                grid[i][j].setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 2));
                if ((i + j) % 2 == 0) grid[i][j].setBackground(CustomColor.WHITE_1);
                else grid[i][j].setBackground(CustomColor.BLUE_1);
                int finalI = i; int finalJ = j;
                grid[i][j].addActionListener(e -> pieceClick(finalI, finalJ));
                chessBoard.add(grid[i][j]);
            }
        }
    }

    /**
     * moves pieces
     * @param i
     * @param j
     */
    private void pieceClick(int i, int j) {
        if (pieceSelected) {
            if (i != selectedXY[0] || j != selectedXY[1]) {
                // TODO add legal move logic
                grid[i][j].setIcon(grid[selectedXY[0]][selectedXY[1]].getIcon());
                grid[selectedXY[0]][selectedXY[1]].setIcon(null);
            }

            if ((selectedXY[0] + selectedXY[1]) % 2 == 0) grid[selectedXY[0]][selectedXY[1]].setBackground(CustomColor.WHITE_1);
            else grid[selectedXY[0]][selectedXY[1]].setBackground(CustomColor.BLUE_1);
            pieceSelected = false;
        } else {
            selectedXY = new int[]{i, j};

            if (grid[i][j].getIcon() != null) {
                if ((i + j) % 2 == 0) grid[i][j].setBackground(CustomColor.WHITE_2);
                else grid[i][j].setBackground(CustomColor.BLUE_2);
                pieceSelected = true;
            }
        }
    }

    /**
     * Initialize sprites
     * @return
     */
    private ImageIcon[] initSprites() {
        String[] fileNames = {
                "WhitePawn", "WhiteRook", "WhiteHorse", "WhiteBishop", "WhiteKing","WhiteQueen",
                "BlackPawn", "BlackRook", "BlackHorse", "BlackBishop", "BlackKing","BlackQueen"
        };
        ImageIcon[] sprites = new ImageIcon[12];
        for (int i = 0; i < sprites.length; i++) {
            sprites[i] = new ImageIcon(new ImageIcon("resources/chess/" + fileNames[i] + ".png").getImage().getScaledInstance(SQUARE_SIZE - 10, SQUARE_SIZE - 10, Image.SCALE_SMOOTH));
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
                    grid[i][j].setIcon((sprites[START_BOARD[i][j]]));
                } else {
                    grid[i][j].setIcon(null);
                }
            }
        }
    }

}
