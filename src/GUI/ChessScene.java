package GUI;

import game.Piece;
import game.connect_four.ConnectFourPiece;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ChessScene extends GameScene {
    private JPanel chessPanel;
    private JPanel chessBoard;
    private JPanel roundBorder;
    private final int BOARD_LENGTH = 8;
    private final int SQUARE_SIZE;
    private JButton[][] grid = new JButton[BOARD_LENGTH][BOARD_LENGTH];
    private final ImageIcon[] SPRITES;
    private boolean pieceTapped = false;
    private int[] tappedXY;
    private int[] startHoldXY;
    private int[] endHoldXY;
    private boolean pieceHeld = false;
    private Icon newIcon;
    private Icon oldIcon;
    /*
    -1 = EMPTY
    0 = W_Pawn | 1 = W_Rook | 2 = W_Horse | 3 = W_Bishop | 4 = W_King | 5 = W_Queen
    6 = B_Pawn | 7 = B_Rook | 8 = B_Horse | 9 = B_Bishop | 10 = B_King | 11 = B_Queen
     */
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

    ChessScene() {
        super();

        SQUARE_SIZE = this.getHeight()/(BOARD_LENGTH + 1);
        SPRITES = initSprites();

        chessPanel = new JPanel(new BorderLayout());
        chessBoard = new JPanel(new GridLayout(BOARD_LENGTH, BOARD_LENGTH));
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

        chessPanel.setBackground(CustomColor.BLUE_2);
        chessPanel.setBorder(BorderFactory.createLineBorder(chessPanel.getBackground(), SIDE_BORDER));

        chessBoard.setBackground(CustomColor.DARK_BLUE_1);

        roundBorder.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 15, true));
        roundBorder.setBackground(null);

        initGrid();
        //updateBoard(START_BOARD);
        updateBoard(flipGrid(START_BOARD));

        roundBorder.add(chessBoard);
        chessPanel.add(roundBorder, BorderLayout.CENTER);
        game.add(chessPanel, BorderLayout.CENTER);
    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void assignImages() {

    }

    private int[][] flipGrid(int[][] board) {
        int [][] flippedGrid = new int[BOARD_LENGTH][BOARD_LENGTH];
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                flippedGrid[flipCoordinate(i)][flipCoordinate(j)] = board[i][j];
            }
        }
        return flippedGrid;
    }

    private int flipCoordinate(int i) {
        return BOARD_LENGTH - i - 1;
    }

    /**
     * Initialize grid of buttons
     */
    private void initGrid() {
        for (int i = 0; i < BOARD_LENGTH; i++) {
            for (int j = 0; j < BOARD_LENGTH; j++) {
                // TODO make button less like a button, no click feedback and no gradient
                grid[i][j] = new JButton();
                grid[i][j].setFocusable(false);
                grid[i][j].setRolloverEnabled(false);
                grid[i][j].setFocusPainted(false);
                grid[i][j].setBorder(null);
                if ((i + j) % 2 == 0) grid[i][j].setBackground(CustomColor.WHITE_2);
                else grid[i][j].setBackground(CustomColor.BLUE_2);
                int finalI = i; int finalJ = j;
                grid[i][j].addMouseListener(new MouseListener() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        pieceClick(finalI, finalJ);
                    }

                    @Override
                    public void mousePressed(MouseEvent e) {
                        newIcon = grid[finalI][finalJ].getIcon();
                        startHoldXY = new int[]{finalI, finalJ};
                        pieceHeld = true;
                    }

                    @Override
                    public void mouseReleased(MouseEvent e) {
                        // TODO add legal move logic
                        if (true) {
                            grid[startHoldXY[0]][startHoldXY[1]].setIcon(null);
                            grid[endHoldXY[0]][endHoldXY[1]].setIcon(newIcon);
                        } else {
                            grid[startHoldXY[0]][startHoldXY[1]].setIcon(newIcon);
                            grid[endHoldXY[0]][endHoldXY[1]].setIcon(oldIcon);
                        }
                        pieceHeld = false;
                        oldIcon = null;
                    }

                    @Override
                    public void mouseEntered(MouseEvent e) {
                        if (pieceHeld) {
                            oldIcon = grid[finalI][finalJ].getIcon();
                            grid[finalI][finalJ].setIcon(newIcon);
                        }
                        endHoldXY = new int[]{finalI, finalJ};
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        if (pieceHeld) {
                            if (pieceTapped) resetPieceTapped();
                            grid[finalI][finalJ].setIcon(oldIcon);
                        }
                    }
                });
                chessBoard.add(grid[i][j]);
                // TODO show where a piece can go?
            }
        }
    }

    /**
     * moves pieces
     * selectedXY is startXY
     * i and j is endXY
     * @param i Y location of click
     * @param j X location of click
     */
    private void pieceClick(int i, int j) {
        if (pieceTapped) {
            if (i != tappedXY[0] || j != tappedXY[1]) {
                // TODO add legal move logic
                grid[i][j].setIcon(grid[tappedXY[0]][tappedXY[1]].getIcon());
                grid[tappedXY[0]][tappedXY[1]].setIcon(null);
            }

            System.out.println("From: (" + tappedXY[0] + ", " + tappedXY[1] + ")" + " To: (" + i + ", " + j + ")\n");
            System.out.println("From: (" + (flipCoordinate(tappedXY[0])) + ", " + (flipCoordinate(tappedXY[1])) + ")" + " To: (" + (flipCoordinate(i)) + ", " + (flipCoordinate(j)) + ")\n");
            resetPieceTapped();
        } else {
            tappedXY = new int[]{i, j};

            if (grid[i][j].getIcon() != null) {
                grid[i][j].setBackground(CustomColor.BLUE_1);
                pieceTapped = true;
            }
        }
    }

    /**
     * Resets the piece currently tapped
     */
    private void resetPieceTapped() {
        if ((tappedXY[0] + tappedXY[1]) % 2 == 0) grid[tappedXY[0]][tappedXY[1]].setBackground(CustomColor.WHITE_2);
        else grid[tappedXY[0]][tappedXY[1]].setBackground(CustomColor.BLUE_2);
        pieceTapped = false;
    }

    /**
     * Initialize sprites
     * @return all the chess sprites
     */
    private ImageIcon[] initSprites() {
        String[] fileNames = {
                "WhitePawn", "WhiteRook", "WhiteHorse", "WhiteBishop", "WhiteKing","TempWhiteQueen",
                "BlackPawn", "BlackRook", "BlackHorse", "BlackBishop", "BlackKing","TempBlackQueen"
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

    /*
    TODO NEED TO FINISHED SWITCH
    private int[][] boardConvert(Piece[][] board) {
        int[][] intBoard = new int[BOARD_LENGTH][BOARD_LENGTH];
        for (Piece[] i : board) {
            for (Piece j : i) {
                switch (j.getSymbol()) {
                    case :
                        intBoard[j.getRow()][j.getCol()] = 0;
                        break;
                    case :
                        intBoard[j.getRow()][j.getCol()] = 1;
                        break;
                }
            }
        }
        return intBoard;
    }

     */
}
