package GUI.Games;

import GUI.CustomButton;
import GUI.CustomColor;
import game.Piece;
import game.tic_tac_toe.TicTacToePiece;
import networking.Client;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class TicTacToe extends GameScene {

    private JPanel ticTacToePanel;
    private JPanel roundBorder;
    private JPanel ticTacToeBoard;
    private final int BOARD_LENGTH = 3;
    private final int SQUARE_SIZE;
    private final ImageIcon[] SPRITES;
    private CustomButton[][] grid = new CustomButton[BOARD_LENGTH][BOARD_LENGTH];

    public TicTacToe(Client client) {
        super(client);
        nimbusLookAndFeel();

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

        defaultLookAndFeel();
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
                grid[i][j] = new CustomButton();
                grid[i][j].setBackground(CustomColor.WHITE_2);
                int finalI = i; int finalJ = j;
                grid[i][j].addActionListener(e -> pieceClick(finalI, finalJ));
                ticTacToeBoard.add(grid[i][j]);
            }
        }
    }

    private void pieceClick(int i, int j) {
        client.placePiece(i, j);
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

    protected void updateBoard(int[][] board) {
        System.out.println("Board Updated");
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                if (board[i][j] != 0) {
                    grid[i][j].setSprite((SPRITES[board[i][j] - 1]));
                } else {
                    grid[i][j].setSprite(null);
                }
            }
        }
    }

    /**
     * Should convert Piece[][] to int[][]
     * @param board the board in a Piece[][]
     * @return the board in an int[][]
     */
    protected int[][] boardConvert(Piece[][] board) {
        int[][] intBoard = new int[BOARD_LENGTH][BOARD_LENGTH];
        for (Piece[] i : board) {
            for (Piece j : i) {
                if (j != null) {
                    switch (j.getSymbol()) {
                        case TicTacToePiece.SYMBOL_X:
                            intBoard[j.getRow()][j.getCol()] = 1;
                            break;
                        case TicTacToePiece.SYMBOL_O:
                            intBoard[j.getRow()][j.getCol()] = 2;
                            break;
                    }
                }
            }
        }
        return intBoard;
    }
}