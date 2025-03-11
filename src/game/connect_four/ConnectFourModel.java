package game.connect_four;

import game.GameModel;

public class ConnectFourModel extends GameModel {
    //Recommended might change
    public ConnectFourModel(int totalRows, int totalCols, Class<?> allowedPieceClass) {
        super( totalRows, totalCols, allowedPieceClass );
    }
//Check functions, like win conditions or full board
    //winCol(piece) - C
    //winRow(piece) - A
    //ForwardSlashDiagonal(piece) / - C
    //BackwardSlashDiagonl(piece) \ - A
    //checkFull - C
    //toString - A
}
