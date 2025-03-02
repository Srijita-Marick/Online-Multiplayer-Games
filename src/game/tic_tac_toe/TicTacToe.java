package game.tic_tac_toe;

public class TicTacToe {
    /**
     * The pieces that are allowed on a Tic Tac Toe board.
     */
    public static final char[] ALLOWED_PIECES = {'X', 'O'};
    /**
     * An empty space, representing an empty piece.
     * Or more accurately, the absence of a piece.
     * How... empty.
     */
    public static final char EMPTY_PIECE = ' ';
    /**
     * The total rows for this game's board.
     */
    public static final int TOTAL_ROWS = 3;
    /**
     * The total columns for this game's board.
     */
    public static final int TOTAL_COLUMNS = 3;
    /**
     * The length of a winning line.
     */
    public static final int WINNING_LINE_LENGTH = 3;
    /**
     * The game is being played while this boolean is set to true.
     */
    private boolean playing = true;
    /**
     * Array or list of players in the game.
     */
    private int[] players = {1, 2};
    /**
     * The player currently taking a turn.
     */
    private int currentPlayer = players[0];
    /**
     * The board containing pieces
     */
    private final char[][] board = new char[TOTAL_ROWS][TOTAL_COLUMNS];

    /**
     * Run the game.
     */
    public void run() {
        clearBoard();
        while (playing) {
            /*
            Game loop goes here.
            E.g., player input.
             */
        }
        System.out.println("Winner: Player " + currentPlayer);
    }

    /**
     * Clears the board.
     */
    public void clearBoard() {
        for (int i = 0; i < TOTAL_ROWS; i++) {
            for (int j = 0; j < TOTAL_COLUMNS; j++) {
                board[i][j] = EMPTY_PIECE;
            }
        }
    }

    /**
     * Checks if given coordinates are valid coordinates on the board.
     * @param x x-coordinate on the board
     * @param y y-coordinate on the board
     * @return True, iff coordinates are valid.
     */
    public boolean validCoordinate(int x, int y) {
        return (0 <= x && x <= TOTAL_ROWS && 0 <= y && y <= TOTAL_COLUMNS);
    }

    /**
     * Checks if given piece is a valid piece.
     * @param piece piece to check
     * @return True, iff piece is valid.
     */
    public boolean validPiece(char piece) {
        return (piece == ALLOWED_PIECES[0] || piece == ALLOWED_PIECES[1]);
    }

    /**
     * Places a piece and checks for winning condition.
     * @param x x-coordinate on the board
     * @param y y-coordinate on the board
     * @param piece the piece to be place
     */
    public void placePiece(int x, int y, char piece) {
        if (validCoordinate(x, y) && validPiece(piece)) {
            board[x][y] = piece;
        }
        else {
            throw new IllegalArgumentException("Illegal piece: " + piece);
        }
    }

    /**
     * Searches for a winning pattern, starting from some coordinates.
     * @param x x-coordinate to originate search from
     * @param y y-coordinate to originate search from
     * @param piece piece used for winning pattern search
     * @return True, iff a winning pattern is connected to the given coordinates.
     */
    public boolean isWin(int x, int y, char piece) {
        /*
        I know this is an ugly conditional...
        This is probably one of the nicer ways I could make it look.
         */
        return (
            getHorizontalLineLength(x, y, piece) >= WINNING_LINE_LENGTH
                ||
            getVerticalLineLength(x, y, piece) >= WINNING_LINE_LENGTH
                ||
            getForwardSlashLineLength(x, y, piece) >= WINNING_LINE_LENGTH
                ||
            getBackwardSlashLineLength(x, y, piece) >= WINNING_LINE_LENGTH
        );
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '—' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece that is being checked
     * @return The length of the line.
     */
    public int getHorizontalLineLength(int x, int y, char piece) {
        if (validCoordinate(x, y) && board[x][y] == piece) {
            return getHorizontalLineLength(x-1, y, piece) + 1 + getHorizontalLineLength(x+1, y, piece);
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '|' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece that is being checked
     * @return The length of the line.
     */
    public int getVerticalLineLength(int x, int y, char piece) {
        if (validCoordinate(x, y) && board[x][y] == piece) {
            return getVerticalLineLength(x, y-1, piece) + 1 + getVerticalLineLength(x, y+1, piece);
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '\' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece that is being checked
     * @return The length of the line.
     */
    public int getForwardSlashLineLength(int x, int y, char piece) {
        if (validCoordinate(x, y) && board[x][y] == piece) {
            return getForwardSlashLineLength(x-1, y-1, piece) + 1 + getForwardSlashLineLength(x+1, y+1, piece);
        }
        return 0;
    }

    /**
     * Calculates the amount of consecutive pieces in a line, following the '/' pattern.
     * @param x x-coordinate being checked
     * @param y y-coordinate being checked
     * @param piece piece that is being checked
     * @return The length of the line.
     */
    public int getBackwardSlashLineLength(int x, int y, char piece) {
        if (validCoordinate(x, y) && board[x][y] == piece) {
            return getBackwardSlashLineLength(x-1, y+1, piece) + 1 + getBackwardSlashLineLength(x+1, y-1, piece);
        }
        return 0;
    }
}
