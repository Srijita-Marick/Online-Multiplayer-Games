package game.chess.pieces;
import game.chess.ChessModel;
import game.chess.ChessPiece;
import game.GameModel;
public class King extends ChessPiece {
    public boolean hasMoved;
    public King(int x, int y, long ownerID) {
        super( x, y, (ownerID == TEAM_1) ? KING_SOLID : KING_HOLLOW, ownerID );
        this.hasMoved = false;
    }
    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        System.out.println("lll");
        if (!game.isValidCoordinate(startRow, startCol) || !game.isValidCoordinate(endRow, endCol)) {
            return false;
        }
        ChessPiece piece = (ChessPiece) game.getPieceAt(startRow, startCol);
        if (piece == GameModel.NO_PIECE || piece.getOwnerID() != this.getOwnerID() || !(piece instanceof King)) {
            return false;
        }
        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        boolean checkmate = false;
        if (targetPiece != GameModel.NO_PIECE || targetPiece != null || targetPiece instanceof King) {
            checkmate = true;
        }
        System.out.println(endCol);
        System.out.println(startCol);
        System.out.println(endRow);
        System.out.println(startRow);
        if (Math.abs(endRow - startRow) == 0 && Math.abs(endCol - startCol) == 0) {
            System.out.println("33");
            return false;
        }
        if (Math.abs(endRow - startRow) <= 1 && Math.abs(endCol - startCol) <= 1) {
            if (targetPiece != GameModel.NO_PIECE && targetPiece.getOwnerID() == this.getOwnerID()) {
                return false;
            } else if (targetPiece != GameModel.NO_PIECE && targetPiece.getOwnerID() != this.getOwnerID()) {
                hasMoved = true;
                return super.capture(startRow, startCol, endRow, endCol, game, checkmate);
            } else {
//                System.out.println(targetPiece);
//                System.out.println("for y");
                hasMoved = true;
                return true;
            }
        }
        return false;
    }
}
