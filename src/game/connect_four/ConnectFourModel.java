package game.connect_four;

import game.GameModel;
import game.Piece;

public class ConnectFourModel extends GameModel {
    //Recommended might change
    public ConnectFourModel(int totalRows, int totalCols, Class<?> allowedPieceClass) {
        super( totalRows, totalCols, allowedPieceClass );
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
    @Override
    public String toString(){
        StringBuilder printout = new StringBuilder( "/n CONNECT4 GAME BOARD\n" );
        for (int i = 0; i < getTotalRows(); i++) {
            for (int j = 0; j < getTotalCols(); j++) {
                printout.append( "[" ).append( getPiece( i, j ) ).append( "]" );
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
