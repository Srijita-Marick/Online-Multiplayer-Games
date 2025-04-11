package game.chess.pieces;
import game.GameModel;
import game.chess.ChessModel;
import game.chess.ChessPiece;
public class Queen extends ChessPiece {
    public Queen(int x, int y, long ownerID) {
        super(x, y, (ownerID == TEAM_1) ? QUEEN_SOLID : QUEEN_HOLLOW, ownerID);
    }
    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
//        System.out.println("ppppppppp");
        if (!game.isValidCoordinate(startRow, startCol) || !game.isValidCoordinate(endRow, endCol)) {
            System.out.println("1");
            return false;
        }
        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == GameModel.NO_PIECE || piece.getOwnerID() != this.getOwnerID() || !(piece instanceof Queen)) {
            System.out.println("2");
            return false;
        }
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece != GameModel.NO_PIECE && targetPiece.getOwnerID() == this.getOwnerID()) {
            System.out.println("3");
            return false;
        }
        boolean checkmate = false;
        if (targetPiece != GameModel.NO_PIECE || targetPiece != null || targetPiece instanceof King) {
            checkmate = true;
        }
        int deltaRow = Math.abs(endRow - startRow);
        int deltaCol = Math.abs(endCol - startCol);
        boolean vertical = false;
        boolean horizontal = false;
        if (deltaRow != 0 && deltaCol != 0 && deltaRow != deltaCol){
            System.out.println("4");
            return false;
        }
//        System.out.println(startCol);
//        System.out.println(startRow);
//        System.out.println(endCol);
//        System.out.println(endRow);
        if ((deltaCol== 0 && deltaRow != 0) || (deltaCol!= 0 && deltaRow == 0) || (deltaCol == deltaRow)){
            System.out.println("if");
            if (super.isClearPathInPiece(startRow, startCol, endRow, endCol, game)){
                System.out.println("row col"+piece.getRow()+","+piece.getCol()+","+endRow+","+endCol);
                System.out.println("post if");
                if ((targetPiece != GameModel.NO_PIECE || targetPiece != null) && targetPiece.getOwnerID() == this.getOwnerID()) {
                    System.out.println("5");
                    return false;
                }else if ((targetPiece != GameModel.NO_PIECE || targetPiece != null) && targetPiece.getOwnerID() != this.getOwnerID()){
                    System.out.println("bbbbbbbbb");
                    return super.capture(startRow, startCol, endRow, endCol, game, checkmate);
                }else{
                    System.out.println("aaaaa");
                    return true;
                }
            }else{
                System.out.println("8");
            }
        }
        System.out.println("6");
        return false;
    }
}
