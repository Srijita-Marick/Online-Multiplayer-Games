package game.chess.pieces;

import game.chess.ChessModel;
import game.chess.ChessPiece;

import java.awt.*;

public class Pawn extends ChessPiece {

    public Pawn(int x, int y, char symbol, long ownerID) {
        super(x, y, symbol, ownerID);
    }

    public boolean isFirstMove() {
        return switch ((int) getOwnerID()) {
            //TEAM 1 is white
            //TEAM 2 is black
            case (int) TEAM_1 -> getRow() == 6;
            case (int) TEAM_2 -> getRow() == 1;
            default -> false;
        };
    }

    @Override
    public boolean isValid(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;

        if (deltaCol != 0) {
            return false;
        }

        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;

        if (isFirstMove()) {
            return (rankAdvancingDisplacement == 1 || rankAdvancingDisplacement == 2);
        }
        return (rankAdvancingDisplacement == 1);
    }

    public boolean isValidAttackPattern(int startRow, int startCol, int endRow, int endCol) {
        int deltaRow = endRow - startRow;
        int deltaCol = endCol - startCol;
        int rankAdvancingDirection = getRankAdvancingDirection();
        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;
        int fileChangingDistance = Math.abs(deltaCol);

        return (rankAdvancingDisplacement == 1 && fileChangingDistance == 1);
    }

    public int getRankAdvancingDirection() {
        return switch ((int) getOwnerID()) {
            case (int) ChessPiece.TEAM_1 -> -1;
            case (int) ChessPiece.TEAM_2 -> 1;
            default -> 0;
        };
    }

//    @Override
//    public boolean move(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
//        if (!game.isValidCoordinate(endRow, endCol)) {
//            return false;
//        }
//
//        int deltaRow = endRow - startRow;
//        int deltaCol = endCol - startCol;
//        int rankAdvancingDirection = getRankAdvancingDirection();
//        int rankAdvancingDisplacement = deltaRow * rankAdvancingDirection;
//        int fileChangingDistance = Math.abs(deltaCol);
//
//        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
//
//        if (fileChangingDistance == 0) {
//            if (rankAdvancingDisplacement == 1 && targetPiece == null) {
//                return !game.isKingUnderAttack(this.getOwnerID());
//            }
//            if (rankAdvancingDisplacement == 2 && isFirstMove() && targetPiece == null &&
//                    game.getPieceAt(startRow + rankAdvancingDirection, startCol) == null) {
//                return !game.isKingUnderAttack( this.getOwnerID());
//            }
//        }
//
//        if (rankAdvancingDisplacement == 1 && fileChangingDistance == 1 && targetPiece != null &&
//                targetPiece.getOwnerID() != this.getOwnerID()) {
//            return !game.isKingUnderAttack( this.getOwnerID());
//        }
//
//        return false;
//    }

    @Override
    public boolean capture(int startRow, int startCol, int endRow, int endCol, ChessModel game) {
        if (!isValidAttackPattern(startRow, startCol, endRow, endCol)) {
            return false;
        }

        ChessPiece targetPiece = (ChessPiece) game.getPieceAt(endRow, endCol);
        if (targetPiece == null || targetPiece.getOwnerID() == this.getOwnerID()) {
            return false;
        }

        return !game.isKingUnderAttack( this.getOwnerID());
    }
    //choose which piece they want
    private ChessPiece choosePromotionPiece(ChessPiece chosenPiece){ //promotion is now handled according to which piece the gui gives
        //choose a piece
        return switch (chosenPiece) {
            case Queen q -> new Queen(this.getRow(), this.getCol(), this.getSymbol(), this.getOwnerID());
            case Bishop b -> new Bishop(this.getRow(), this.getCol(), this.getSymbol(), this.getOwnerID());
            case Rook r -> new Rook(this.getRow(), this.getCol(), this.getSymbol(), this.getOwnerID());
            case Knight k-> new Knight(this.getRow(), this.getCol(), this.getSymbol(), this.getOwnerID());
            default -> throw new IllegalArgumentException("Invalid piece type for promotion");
        };
    }
    public void promote(ChessModel model,int row,int col, ChessPiece chosenPiece){
        //depending on what they want to promote to, call the helper method to choose a piece
        try{
            ChessPiece promotionPiece = choosePromotionPiece(chosenPiece);
            model.setPieceAt(row,col, promotionPiece); //replace the piece
        }catch (Exception e){
            System.out.println("could not update piece"+e.getMessage());
        }

    }

    // Helper method to determine if the pawn is on its promotion row
    public boolean isPromotionRow(int row){
        //Team1 promotes if they reach the top row (0) and row 7 for team 2
        return(getOwnerID()==TEAM_1&& row==0)||(getOwnerID()==TEAM_2 && row==7);
    }
}
