package GUI.Games;

import GUI.CustomColor;
import GUI.RoundButton;
import game.Piece;
import game.connect_four.ConnectFourPiece;
import networking.Client;

import javax.swing.*;
import java.awt.*;

public class ConnectFour extends GameScene {

    private JPanel connectFourPanel;
    private JPanel roundBorder;
    private JPanel connectFourBoard;
    private final int BOARD_WIDTH = 7;
    private final int BOARD_HEIGHT = 6;
    private final int SQUARE_SIZE;
    private final ImageIcon[] SPRITES;
    private RoundButton[][] grid = new RoundButton[BOARD_HEIGHT][BOARD_WIDTH];

    public ConnectFour(Client client) {
        super(client);
        nimbusLookAndFeel();

        SQUARE_SIZE = this.getHeight()/(BOARD_HEIGHT + 1);
        SPRITES = initSprites();

        connectFourPanel = new JPanel(new BorderLayout());
        connectFourBoard = new JPanel(new GridLayout(BOARD_HEIGHT, BOARD_WIDTH, 5, 5));
        roundBorder = new JPanel(new GridLayout(1, 1)) {
            // Square magic
            @Override
            public void doLayout() {
                int size = Math.min(getWidth(), getHeight());
                setSize(size, size * 6/7);
                setLocation((getParent().getWidth() - size) / 2, (getParent().getHeight() - (size * 6/7)) / 2);
                super.doLayout();
            }
        };

        connectFourPanel.setBackground(CustomColor.BLUE_2);
        connectFourPanel.setBorder(BorderFactory.createLineBorder(connectFourPanel.getBackground(), SIDE_BORDER));

        connectFourBoard.setBackground(CustomColor.DARK_BLUE_1);

        roundBorder.setBorder(BorderFactory.createLineBorder(CustomColor.DARK_BLUE_1, 15, true));
        roundBorder.setBackground(null);

        initGrid();
        roundBorder.add(connectFourBoard);
        connectFourPanel.add(roundBorder, BorderLayout.CENTER);
        game.add(connectFourPanel, BorderLayout.CENTER);

        defaultLookAndFeel();
    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void assignImages() {

    }

    private void initGrid() {
        for (int i = 0; i < BOARD_HEIGHT; i++) {
            for (int j = 0; j < BOARD_WIDTH; j++) {
                grid[i][j] = new RoundButton();
                int finalI = i; int finalJ = j;
                grid[i][j].addActionListener(e -> pieceClick(finalI, finalJ));
                // TODO show where piece would go when hovering over a spot
                /*
                grid[i][j].addMouseListener(new MouseListener() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        pieceClick(finalI, finalJ);
                    }

                    @Override
                    public void mousePressed(MouseEvent e) {

                    }

                    @Override
                    public void mouseReleased(MouseEvent e) {

                    }

                    @Override
                    public void mouseEntered(MouseEvent e) {
                        for (int k = BOARD_HEIGHT - 1; k >= 0; k--) {
                            if (grid[k][finalJ].getSprite() == null) {
                                grid[k][finalJ].setSprite(SPRITES[0]);
                                break;
                            }
                        }
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        for (int k = BOARD_HEIGHT - 1; k >= 0; k--) {
                            if (grid[k][finalJ].getSprite() == SPRITES[0]) {
                                grid[k][finalJ].setSprite(null);
                                break;
                            }
                        }
                    }
                });
                 */
                connectFourBoard.add(grid[i][j]);
            }
        }
    }

    private void pieceClick(int i, int j) {
        // TODO TEMP
        grid[i][j].setSprite(SPRITES[i%2]);
        client.placePiece(i, j);
    }

    private ImageIcon[] initSprites() {
        // TODO temp icons
        String[] fileNames = {
                "piece1", "piece2"
        };
        ImageIcon[] sprites = new ImageIcon[2];
        for (int i = 0; i < sprites.length; i++) {
            sprites[i] = new ImageIcon(new ImageIcon("resources/connect_four/" + fileNames[i] + ".png").getImage().getScaledInstance(SQUARE_SIZE - 15, SQUARE_SIZE - 15, Image.SCALE_SMOOTH));
        }
        return sprites;
    }

    protected void updateBoard(int[][] board) {
        for (int i = 0; i < BOARD_HEIGHT; i++) {
            for (int j = 0; j < BOARD_WIDTH; j++) {
                if (board[i][j] >= 0) {
                    grid[i][j].setSprite((SPRITES[board[i][j]]));
                } else {
                    grid[i][j].setSprite(null);
                }
            }
        }
    }

    protected int[][] boardConvert(Piece[][] board) {
        int[][] intBoard = new int[BOARD_HEIGHT][BOARD_WIDTH];
        for (Piece[] i : board) {
            for (Piece j : i) {
                switch (j.getSymbol()) {
                    case ConnectFourPiece.HOLLOW_CIRCLE:
                        intBoard[j.getRow()][j.getCol()] = 0;
                        break;
                    case ConnectFourPiece.SOLID_CIRCLE:
                        intBoard[j.getRow()][j.getCol()] = 1;
                        break;
                }
            }
        }
        return intBoard;
    }
}
