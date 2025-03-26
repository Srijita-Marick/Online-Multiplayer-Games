package game.connect_four;

import game.GameModel;
import game.Piece;

public class ConnectFourModel extends GameModel {
    // Close game, for forfeit or win
    // Recommended might change
    public ConnectFourModel(int totalRows, int totalCols, Class<?> allowedPieceClass) {
        super( totalRows, totalCols, allowedPieceClass);
    }
    protected boolean winRow(Piece piece) {
        //use to get if there is a win in this row, needs x and y coords
        if (getHorizontalLineLength( piece.getX(), piece.getY(), piece.getClass())==4){
            return true;
        }
        return false;
    }
    protected boolean winBackwardDiagonal(Piece piece) {
        if(getHorizontalLineLength(piece.getX(), piece.getY(), piece.getClass())==4){
            return true;
        }
        return false;
    }

    /**
     * Check forward slash / win. x+1 means we go 1 above the current row and then y+1 means 1 to the right of this column which is essentially the piece at the diagonal
     * @param piece
     * @return
     */
    protected boolean winforwardDiagonal(Piece piece) {
        if (getHorizontalLineLength(piece.getX()-1, piece.getY()+1, piece.getClass())==4){
            return true;
        }
        return false;
    }
    // stay in the same column (y coordinate) and keep moving up to check for a win
    protected boolean winColumn(Piece piece) {
        if (getHorizontalLineLength(piece.getX()+1, piece.getY(), piece.getClass())==4){
            return true;
        }
        return false;
    }
    // check the top row of that specific column. as long as it is null, the board is not full yet
    public boolean checkFull( int column) {
        if(board[0][column]==null){
            return false;
        }else{
            return true;
        }
    }
    @Override
    public String toString(){
        StringBuilder printout = new StringBuilder( "/n CONNECT4 GAME BOARD\n" );
        for (int i = 0; i < getTotalRows(); i++) {
            for (int j = 0; j < getTotalCols(); j++) {
                printout.append( "[" ).append( getPieceAt( i, j ) ).append( "]" );
            }
            printout.append( "\n" );
        }
        return printout.toString();
    }
    // Check functions, like win conditions or full board
    // winCol(piece) - C
    // winRow(piece) - A
    // ForwardSlashDiagonal (piece)  / - C
    // BackwardSlashDiagonal (piece) \ - A
    // checkFull - C
    // toString - A
}
