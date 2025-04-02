package game.connect_four;

import game.GameModel;
import game.Piece;

public class ConnectFourModel extends GameModel {
    public static final int ROWS = 6;
    public static final int COLUMNS = 7;
    // Close game, for forfeit or win
    // Recommended might change
    public ConnectFourModel() {
        super(new ConnectFourPiece[ROWS][COLUMNS]);
    }
    /**
     * This function checks if there is a win horizontally
     * @param piece requires the current piece to check and see if there is a win
     */
    protected boolean winRow(Piece piece) {
        //use to get if there is a win in this row, needs x and y coords
        if (getHorizontalLineLength( piece.getRow(), piece.getCol(), piece.getClass())==4){
            return true;
        }
        return false;
    }

    /**
     * This function checks for wins in a backslash diagonal, so row
     * @param piece
     * @return
     */
    protected boolean winBackwardDiagonal(Piece piece) {
        if(getHorizontalLineLength(piece.getRow(), piece.getCol(), piece.getClass())==4){
            return true;
        }
        return false;
    }

    /**
     * Check forward slash / win. row+1 means we go 1 above the current row and then col+1 means 1 to the right of this column which is essentially the piece at the diagonal
     * @param piece
     * @return
     */
    protected boolean winforwardDiagonal(Piece piece) {
        if (getForwardSlashLineLength(piece.getRow(), piece.getCol(), piece.getClass())==4){
            return true;
        }
        return false;
    }
    // stay in the same column and keep moving up to check for a win
    protected boolean winColumn(Piece piece) {
        if (getVerticalLineLength(piece.getRow(), piece.getCol(), piece.getClass())==4){
            return true;
        }
        return false;
    }
    // check the top row of that specific column. as long as it is null, the board is not full yet
    protected boolean checkFull( int column) {
        if(board[0][column]==null){
            return false;
        }else{
            return true;
        }
    }
    /**
     * This function is used to determine if the board is completely full
     * @return boolean true if the board is full false otherwise.
     */
    protected boolean draw() {
        /*
        TODO: implement this method
         */
        return false;
    }

    /**
     * This function the logic of placing a piece
     * @param col takes in a column for the piece to go
     * @return int value, row that piece fell to
     */
    protected int dropPiece(int col){
        //The logic of playing a piece
        return 0; //for now, should return the row number
    }
    /**
     * This function is used for getting a view of the board, used in debugging.
     * @return String returns a string representation of the board
     */
   // @Override
   // public String toString(){
   //        StringBuilder printout = new StringBuilder( "/n CONNECT4 GAME BOARD\n" );
   //        for (int i = 0; i < this.board.length; i++) {
   //            for (int j = 0; j < this.board[i].length; j++) {
   //                printout.append( "[" ).append( getPieceAt( i, j ) ).append( "]" );
   //            }
  //            printout.append( "\n" );
  //        }
  //        return printout.toString();
  //    }


    // Check functions, like win conditions or full board
    // winCol(piece) - C
    // winRow(piece) - A
    // ForwardSlashDiagonal (piece)  / - C
    // BackwardSlashDiagonal (piece) \ - A
    // checkFull - C
    // toString - A
}
