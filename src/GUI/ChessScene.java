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
    private final int SQUARE_SIZE = 80;
    private JButton[][] grid = new JButton[BOARD_LENGTH][BOARD_LENGTH];
    private JLabel[] sprites = initSprites();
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

        //chessPanel.setLayout(new GridLayout(1, 1));
        chessPanel.setLayout(new GridBagLayout());

        //chessPanel.setBackground(CustomColor.BLUE_2);
        chessBoard.setLayout(new GridLayout(BOARD_LENGTH, BOARD_LENGTH));
        Dimension gridSize = new Dimension(SQUARE_SIZE*BOARD_LENGTH, SQUARE_SIZE*BOARD_LENGTH);
        chessBoard.setMinimumSize(gridSize);
        chessBoard.setMaximumSize(gridSize);

        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                grid[i][j] = new JButton();
                grid[i][j].setPreferredSize(new Dimension(SQUARE_SIZE, SQUARE_SIZE));
                if ((i + j) % 2 == 0) grid[i][j].setBackground(CustomColor.WHITE_1);
                else grid[i][j].setBackground(CustomColor.BLUE_2);
                int finalI = i; int finalJ = j;
                grid[i][j].addActionListener(e -> pieceClick(finalI, finalJ));
                chessBoard.add(grid[i][j]);
            }
        }

        makeBoard();

        game.add(chessPanel);
    }

    private void pieceClick(int i, int j) {

    }

    private JLabel[] initSprites() {
        String[] fileNames = {
                "WhitePawn", "WhiteRook", "WhiteHorse", "WhiteBishop", "WhiteKing","WhiteQueen",
                "BlackPawn", "BlackRook", "BlackHorse", "BlackBishop", "BlackKing","BlackQueen"
        };
        ImageIcon[] sprites = new ImageIcon[12];
        ImageIcon[] sizedSprites = new ImageIcon[12];
        JLabel[] spriteLabels = new JLabel[12];
        for (int i = 0; i < sprites.length; i++) {
            sprites[i] = new ImageIcon("resources/chess/" + fileNames[i] + ".png");
            sizedSprites[i] = new ImageIcon(sprites[i].getImage().getScaledInstance(SQUARE_SIZE - 10, SQUARE_SIZE - 10, Image.SCALE_SMOOTH));
            spriteLabels[i] = new JLabel(sizedSprites[i]);
        }
        return spriteLabels;
    }

    private void makeBoard() {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                if (START_BOARD[i][j] >= 0) {
                    // TODO might need a better copy, more instances of sprites, or a different method
                    grid[i][j].add(new JLabel(sprites[START_BOARD[i][j]].getIcon()));
                }
                // TODO clear if empty?
            }
        }
    }

}
