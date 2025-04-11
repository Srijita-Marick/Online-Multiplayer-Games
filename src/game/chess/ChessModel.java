package game.chess;
import game.GameModel;
import game.Piece;
import game.chess.pieces.*;
import networking.requestMessages.PromotePawn;

import java.util.ArrayList;
import java.util.Arrays;


import static game.chess.ChessPiece.TEAM_1;
import static game.chess.ChessPiece.TEAM_2;
public class ChessModel extends GameModel {
    /**
     * In Chess, we will assume that "rows" represent the rank.
     * <p></p>
     * Indices 0-7 (from-to) in the first Piece[][] dimension are ranks 8-1 (from-to).
     */
    public static final int ROWS = 8;
    /**
     * In Chess, we will assume that "columns" represent the file.
     * <p></p>
     * Indices 0-7 (from-to) in the second Piece[][] dimension are files a-h (from-to).
     */
    public static final int COLUMNS = 8;
    public static final Class<?> PIECE_CLASS = ChessPiece.class;
    public ChessPiece[] whitePieceArray = new ChessPiece[16];
    public ChessPiece[] blackPieceArray = new ChessPiece[16];
    public ChessModel() {
        super(new ChessPiece[ROWS][COLUMNS]);
    }
    protected void initializePieces() {
        int count = 0;
        for (int col = 0; col < COLUMNS; col++) {
            // Initialize pawns for both teams at their respective starting positions
            blackPieceArray[count] = new Pawn(1, col, TEAM_2);
            setPieceAt(1, col, blackPieceArray[count]);
            whitePieceArray[count] = new Pawn(6, col, TEAM_1);
            setPieceAt(6, col, whitePieceArray[count]);
            count++;
        }
        // Initialize the Rooks for both teams
        Rook wRook = new Rook(7, 0, TEAM_1);
        whitePieceArray[count] = wRook;
        setPieceAt(7,0,wRook);
        Rook bRook = new Rook(0, 0, TEAM_2);
        blackPieceArray[count] = bRook;
        setPieceAt(0,0,bRook);
        count++;
        Rook wRook2 = new Rook(7, 7, TEAM_1);
        whitePieceArray[count] = wRook2;
        setPieceAt(7,7,wRook2);
        Rook bRook2 = new Rook(0, 7, TEAM_2);
        blackPieceArray[count] = bRook2;
        setPieceAt(0,7,bRook2);
        count++;
        // Initialize the Knight for both teams
        Knight wKnight = new Knight(7, 1, TEAM_1);
        whitePieceArray[count] = wKnight;
        setPieceAt(7,1,wKnight);
        Knight bKnight = new Knight(0, 1, TEAM_2);
        blackPieceArray[count] = bKnight;
        setPieceAt(0,1,bKnight);
        count++;
        Knight wKnight2 = new Knight(7, 6, TEAM_1);
        setPieceAt(7,6,wKnight2);
        whitePieceArray[count] = wKnight2;
        Knight bKnight2 = new Knight(0, 6, TEAM_2);
        setPieceAt(0,6,bKnight2);
        blackPieceArray[count] = bKnight2;
        count++;
        // Initialize the bishops for both teams
        Bishop wBishop = new Bishop(7, 2, TEAM_1);
        setPieceAt(7,2,wBishop);
        whitePieceArray[count] = wBishop;
        Bishop bBishop = new Bishop(0, 2, TEAM_2);
        setPieceAt(0,2,bBishop);
        blackPieceArray[count] = bBishop;
        count++;
        Bishop wBishop2 = new Bishop(7, 5, TEAM_1);
        setPieceAt(7,5,wBishop2);
        whitePieceArray[count] = wBishop2;
        Bishop bBishop2 = new Bishop(0, 5, TEAM_2);
        setPieceAt(0,5,bBishop2);
        blackPieceArray[count] = bBishop2;
        count++;
        // Initialize the Queens for both teams
        Queen wQueen = new Queen(7, 3, TEAM_1);
        setPieceAt(7,3,wQueen);
        whitePieceArray[count] = wQueen;
        Queen bQueen = new Queen(0, 3, TEAM_2);
        setPieceAt(0,3,bQueen);
        blackPieceArray[count] = bQueen;
        count++;
        // Initialize the Kings for both teams
        King wKing = new King(7, 4, TEAM_1);
        setPieceAt(7,4,wKing);
        whitePieceArray[count] = wKing;
        King bKing = new King(0, 4, TEAM_2);
        setPieceAt(0,4,bKing);
        blackPieceArray[count] = bKing;
    }
    // TODO Maybe this should be a boolean since what if a move fails?
    @Override
    public boolean movePiece(int toRow, int toCol, Piece piece) {
//        System.out.println("in movepiece==============================");
        //System.out.println(Arrays.deepToString(board));
        ChessPiece targetPiece = (ChessPiece) getPieceAt(toRow, toCol);
       // System.out.println(targetPiece);
        //System.out.println(piece);
        int startCol = piece.getCol();
        int startRow = piece.getRow();
        //System.out.println("in moveif");
        /*
        TODO: Handle movement validation depending on piece type.
        The Knight does not need an unobstructed path.
        The Pawn has a separate attack pattern from its regular movement pattern.
        Make sure to use the Pawn's isValidMovementPattern() vs isValidAttackPattern() appropriately.
        The King should not be able to make moves that will force it into check.
        We should make a separate helper method for determining if a piece can be attacked from some position.
         */
        if (piece instanceof Bishop) {
            Bishop bishop = (Bishop) piece;
            if (bishop.isValid(startRow, startCol, toRow, toCol, this, false)) {
                if (super.movePiece(toRow, toCol, piece) && checkToUndoMove(startRow, startCol, piece, targetPiece)){
                    return true;
                }
            }
        }
        else if (piece instanceof King) {
           // System.out.println("we in king");
            King king = (King) piece;
            boolean check = isUnderAttackCastle(king.getRow(), king.getCol(), king.getOwnerID());
            boolean castle = Math.abs(toCol - startCol) == 2;

            if (castle) {
                long teamNum;
                int kingRow;
                if(piece.getOwnerID() == TEAM_1){
                    teamNum = TEAM_1;
                    kingRow = 7;
                }
                else{
                    teamNum = TEAM_2;
                    kingRow = 0;
                }
                if (toRow== kingRow && piece.getOwnerID() == teamNum) {
                    //Check that the king hasn't moved
                    if (!king.hasMoved) {
                        if (!check) {
                            int direction;
                            int rookCol;
                            if (toCol == 6) {
                                direction = 1;
                                rookCol = 7;
                            }
                            else{
                                direction = -1;
                                rookCol = 0;
                            }

                            if (getPieceAt(toRow, rookCol) != NO_PIECE && getPieceAt(toRow, rookCol).getOwnerID() == teamNum && getPieceAt( toRow, rookCol ) instanceof Rook) {
                                Rook rook = (Rook) getPieceAt(toRow, rookCol);
                                if (!rook.hasMoved) {
                                    //check that the squares are empty
//                                    System.out.println("here1");
                                    boolean canCastle = true;
                                    for (int i = startCol + direction; (0 < i) && (i < COLUMNS - direction); i= i + direction) {
                                        if (getPieceAt(toRow, i) != NO_PIECE || isUnderAttackCastle(toRow, i, king.getOwnerID()) || getPieceAt(toRow, i) instanceof Rook) {
                                            canCastle = false;
                                        }
                                    }
                                    //System.out.println("here");
                                   // System.out.println(canCastle);
//                                    System.out.println("torow tocol");
//                                    System.out.println(toRow);
//                                    System.out.println(toCol);

                                    if ( canCastle) {
                                        super.movePiece(toRow, toCol, king);
                                        super.movePiece(toRow, toCol - direction, rook);
                                        king.hasMoved = true;
                                        rook.hasMoved = true;
                                        return true;
                                    }
                                    else {
                                        return false;
                                    }

                                }
                                else {
                                        return false;
                                    }
                            }
                            else{
                                return false;
                            }
                        }
                        else {
                            return false;
                        }
                    }
                    else{
                        return false;
                    }
                }
                else{
                    return false;
                }
            }
            else {
                if (king.isValid(startRow, startCol, toRow, toCol, this, false)) {

                    if (super.movePiece(toRow, toCol, piece) && checkToUndoMove(startRow, startCol, piece, targetPiece)){

                        return true;
                    }
                }else {
                    return false;
                }
            }
        }
        else if (piece instanceof Knight) {
            Knight knight = (Knight) piece;
//            System.out.println("KNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHTKNIGHT");
            if (knight.isValid(startRow, startCol, toRow, toCol, this, false)) {
                if (super.movePiece(toRow, toCol, piece) && checkToUndoMove(startRow, startCol, piece, targetPiece)){
//                    System.out.println("here???????");
                    return true;
                }
            }
        }
        else if (piece instanceof Pawn) {
//            System.out.println("Pawnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnn");
            Pawn pawn = (Pawn) piece;
            if (pawn.isValid(startRow, startCol, toRow, toCol, this, false)) {
                //do the pawn move firstly so that promotion check can be executed
                boolean didMove = super.movePiece(toRow, toCol, piece);
//                System.out.println("testing test");
//                System.out.println(didMove);
                boolean test = checkToUndoMove(startRow, startCol, piece, targetPiece);
                System.out.println(test);
                System.out.println("yyyyyyyyyyyyyyyyyyy");
                // return didMove; //true if move was successful, false otherwise
                if (didMove && test&& pawn.isPromotionRow(toRow)){ //including check for promotion now that the pawn has moved. If it is in the promotion row, then set the flag for awaiting promotion
//                    System.out.println("hhhhhhhhhhd");
                    pawn.setAwaitingPromotion(true);  //set flag to true
                    return true; // Move successful, awaiting promotion
                }
                // else if case to keep logic as it was just in case it is not in a promotion row
                else if (didMove && test){
//                    System.out.println("hhhhhhhhhhd");
                    return true;   //literally same as it was before i included the pawn check :(
                }else {
                    return false;
                }
            }
        }
        else if (piece instanceof Queen) {
            Queen queen = (Queen) piece;

            if (queen.isValid(startRow, startCol, toRow, toCol, this, false)) {
                if (super.movePiece(toRow, toCol, piece) && checkToUndoMove(startRow, startCol, piece, targetPiece)){
                    return true;
                }
            }
        }
        else if (piece instanceof Rook) {
            Rook rook = (Rook) piece;

            if (rook.isValid(startRow, startCol, toRow, toCol, this, false)) {
                if (super.movePiece(toRow, toCol, piece) && checkToUndoMove(startRow, startCol, piece, targetPiece)){

                    return true;
                }
            }
        }
//        System.out.print("error in 'ChessModel.java' ");
        return false;
    }
    private boolean checkToUndoMove(int startRow, int startCol, Piece piece, Piece target){
//        System.out.println("king is under attack checking");
//        System.out.println(target);
//        System.out.println(piece.getOwnerID());
//        System.out.println(Arrays.deepToString(board));
        System.out.println(isKingUnderAttack(piece.getOwnerID(), this));
        System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX");
        if (isKingUnderAttack(piece.getOwnerID(), this)) {
//            System.out.println("king is under attack ture");
            super.movePiece(startRow, startCol ,piece);
            ChessPiece[] opponentPieces;
            if (target != NO_PIECE || target != null){
//                System.out.println("************");
//                System.out.println(piece);
//                System.out.println("PAWN SHOULD NOT GET HERE");
//                System.out.println("************");
                if (TEAM_1 == target.getOwnerID()) {
                    opponentPieces =  blackPieceArray;
                }else {
                    opponentPieces = whitePieceArray;
                }
                for (int i = 0; i < opponentPieces.length; i++) {
                    if (opponentPieces[i] == NO_PIECE) {
                        opponentPieces[i] = (ChessPiece) target;
                        break;
                    }
                }
                setPieceAt(target.getRow(), target.getCol(), target);


                return false;
            }
            else {
                return false;
            }
        }
        else {
            return true;
        }
    }
    protected boolean isKingUnderAttack(long ownerID, ChessModel game) {
//        System.out.println("kinguncderttackkinguncderttackkinguncderttackkinguncderttackkinguncderttack");
        System.out.println(Arrays.toString(whitePieceArray));
        System.out.println(Arrays.toString(blackPieceArray));
        ChessPiece[] opponentPieces;
        ChessPiece[] myTeam;
        if (TEAM_1 == ownerID) {
            opponentPieces =  blackPieceArray;
            myTeam = whitePieceArray;
        }else {
            opponentPieces = whitePieceArray;
            myTeam = blackPieceArray;
        }
        int myKingRow = -1;
        int myKingCol = -1;
        for (int i = 0; i < myTeam.length; i++){
            if (myTeam[i] instanceof King){
                myKingRow = myTeam[i].getRow();
                myKingCol = myTeam[i].getCol();
            }
        }
        System.out.println("here is the king"+myKingCol+", "+myKingRow+", king"+ Arrays.toString(myTeam));
        if (myKingRow != -1 && myKingCol != -1){
            int opponentPieceRow;
            int opponentPieceCol;
            System.out.println("here is the board for you");
            System.out.println(Arrays.deepToString(board));
            for (int i = 0; i < opponentPieces.length; i++) {
                if (opponentPieces[i] != null || opponentPieces[i] != NO_PIECE){
//                    System.out.println("444444444444424244224424242422424424");
                    opponentPieceRow = opponentPieces[i].getRow();
                    opponentPieceCol = opponentPieces[i].getCol();
                    System.out.println(opponentPieces[i]+"this is i "+" col, row"+opponentPieceRow+", "+opponentPieceCol+","+i);
                    if(opponentPieces[i] instanceof Bishop){
                        System.out.println("111111111111111");
                        if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                            return true;
                        }
//                        else{
//                            return false;
//                        }
                    } else if (opponentPieces[i] instanceof King) {
                        System.out.println("checking if king is attacking king function: iskingunderattack");
                        if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                            return true;
                        }
//                        else {
//                            return false;
//                        }
                    } else if (opponentPieces[i] instanceof Knight) {
                        System.out.println("Instance of Knigt");
                        if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
//                            System.out.println("kkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkkk");
                            return true;
                        }
//                        else {
//                            return false;
//                        }
                    } else if (opponentPieces[i] instanceof Pawn){
                        /// ADD THIS new
//                        System.out.println("instance of pesn");
//                        System.out.println(opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game));
                        if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                            return true;
                        }
//                        else {
//                            return false;
//                        }
                        //System.out.println("pawn function: iskingunderattack");
                    } else if (opponentPieces[i] instanceof Queen) {
                        if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                            return true;
                        }
//                        else {
//                            return false;
//                        }
                    } else if (opponentPieces[i] instanceof Rook) {
                        if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                            return true;
                        }
//                        else {
//                            return false;
//                        }
                    }
                }
            }
        }else {
            return false;
        }
        return false;
    }
    //implement a  promotePawn that will handle promotion
    public void promotePawn(PromotePawn.Promotion promotion) {
        int atRow= -1;
        int atCol= -1;
        long ownerId = -1;
        if (this.getPromotingPawn()!=null){
            atRow= this.getPromotingPawn().getRow();
            atCol= this.getPromotingPawn().getCol();
            ownerId = this.getPromotingPawn().getOwnerID();
        }




        Pawn pawn= new Pawn(atRow,atCol,ownerId);
        if(pawn.isPromotionRow(atRow)){
            pawn.promote(this, atRow, atCol, promotion);//handle promotion
            // I should update the team array with a new piece at the place of the pawn
            //get the promoted piece
            ChessPiece promotedPiece = (ChessPiece) getPieceAt(atRow,atCol); //get the new piece
            //Determine array that should be updated based on the team of the pawn
            ChessPiece[] teamPieces = pawn.getOwnerID()==TEAM_1 ? whitePieceArray : blackPieceArray;
            //find the pawn's index and replace it
            for (int i = 0; i < teamPieces.length; i++) {//loop through array
                if (teamPieces[i].equals(pawn)){ //check for this pawn
                    //TODO test is that pawn is the right pawn and not just the first pawn in the team array list, due to compare
                    teamPieces[i] = promotedPiece; //replace the pawn with the new piece
                    break;  //stop once pawn has been found and replaced
                }
            }
        }
    }
    public Pawn getPromotingPawn(){
        for (Piece[] row : board) {//loop through board and check for pawns with the awaiting promotion flag true
            for (Piece piece : row) {
                if (piece instanceof Pawn && ((Pawn) piece).isAwaitingPromotion()) {
                    return (Pawn) piece;
                }
            }
        }return null;
    }
    // check If any pawn is awaiting on a promotion at all
    public boolean isAwaitingPromotion() {
        for (Piece[] row : board) {//loop through board and check for pawns with the awaiting promotion flag true
            for (Piece piece : row) {
                if (piece instanceof Pawn && ((Pawn) piece).isAwaitingPromotion()) {
                    return true;
                }
            }
        }
        return false;
    }
    public boolean isClearPathCastle(int fromRow, int fromCol, int toRow, int toCol, ChessModel game) {
        //System.out.println("clearpathclearpathclearpathclearpathclearpath make me false");
//        System.out.println(game.getPieceAt(fromRow, fromCol));
//        System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println(Arrays.toString(blackPieceArray));
        if (getPieceAt(fromRow, fromCol) instanceof Pawn){
            Pawn pawn = (Pawn) getPieceAt(fromRow, fromCol);
            if (! pawn.isFirstMove()){
                int direction;
                if (pawn.getOwnerID() == TEAM_1){
                    direction = -1;
                }else{
                    direction = 1;
                }
                if (isValidCoordinate(fromRow + direction, fromCol + 1)) {
                    if (getPieceAt(fromRow + direction, fromCol + 1) instanceof King) {
                        return true;
                    }
                }
                if (isValidCoordinate(fromRow + direction, fromCol - 1)){
                    if (getPieceAt(fromRow + direction, fromCol - 1) instanceof King) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } else if (getPieceAt(fromRow, fromCol) instanceof Knight) {
            return false;
        }else{
          //  System.out.println(getPieceAt(fromRow, fromCol));
            int deltaRow = toRow - fromRow;
            int deltaCol = toCol - fromCol;

            int rowStep = Integer.compare(deltaRow, 0);//talk about this
            int colStep = Integer.compare(deltaCol, 0);

            boolean isDiagonal = Math.abs(deltaRow) == Math.abs(deltaCol);
            boolean isHorizontal = deltaRow == 0 && deltaCol != 0;
            boolean isVertical = deltaCol == 0 && deltaRow != 0;

//        System.out.println(isDiagonal);
//        System.out.println(isHorizontal);
//        System.out.println(isVertical);

            if (!(isDiagonal || isHorizontal || isVertical)) {
//            System.out.println("we in clearpath");
                return false;
            }

            int row = fromRow + rowStep;
            int col = fromCol + colStep;
//        System.out.println(row);
//        System.out.println(col);
//        System.out.println(fromRow);
//        System.out.println(fromCol);
//        System.out.println(rowStep);
//        System.out.println(colStep);

            while (row != toRow || col != toCol) {//does this ever run //talk about this
                ChessPiece piece = (ChessPiece) game.getPieceAt(row, col);
                // If there is a piece, and it's not the King, the path is blocked
                if (piece != NO_PIECE && !(piece instanceof King)) {
                    return false;
                }
                row += rowStep;
                col += colStep;
            }
//        System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println(Arrays.toString(blackPieceArray));
            return true;
        }
    }
    protected boolean isUnderAttackCastle(int row, int col, long ownerID) {
        ChessPiece[] opponentPieces;
        if (TEAM_1 == ownerID) {
            opponentPieces =  blackPieceArray;
        }else {
            opponentPieces = whitePieceArray;
        }

        for (ChessPiece piece : opponentPieces) {
            if (piece == NO_PIECE|| piece == null) {
                continue;
            }

            if (piece instanceof King) {
                continue;
            }

            if (isClearPathCastle(piece.getRow(), piece.getCol(), row, col, this)) {
                return true;
            }
        }

        return false;
    }
    public boolean amIInCheckmate(long ownerID, ChessModel game){
//        System.out.println( Arrays.deepToString( getBoard() ) );
        ChessPiece[] opponentPieces;
        ChessPiece[] myTeam;
        int myTeamNum;
        if (TEAM_1 == ownerID) {
            opponentPieces =  blackPieceArray;
            myTeam = whitePieceArray;
            myTeamNum = 1;
        }else {
            opponentPieces = whitePieceArray;
            myTeam = blackPieceArray;
            myTeamNum = 2;
        }
        boolean myTeamHasKing = false;
        boolean opponentTeamHsKing = false;
        int myKingRow = 0;
        int myKingCol = 0;
        for (int i = 0; i < myTeam.length; i++){
            if (myTeam[i] instanceof King){
                myKingRow = myTeam[i].getRow();
                myKingCol = myTeam[i].getCol();
                myTeamHasKing = true;
            }
            if (opponentPieces[i] instanceof King){
                opponentTeamHsKing = true;
            }
        }
        //check if there are kings on the board
//        System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println(Arrays.toString(blackPieceArray));
        if (myTeamHasKing && opponentTeamHsKing){
            boolean canKingRun = false;
            for (int i = -1; i < 1; i++){//add to row
                for (int j = -1; j < 1; j++){//add to col
//                    System.out.printf( "================="+i+"  "+j );
                    if (!((i == 0) && (j == 0))){//skipping over where is king is already
//                        System.out.printf( ";lj.ljkh;.lkj.ljk.l" );
                        if (isValidCoordinate(myKingRow + i, myKingCol + j)){//if the new row, col is on the board
//                            System.out.println("Valid good");
//                            System.out.println(getPieceAt(myKingRow + i, myKingCol + j));
                            if (! isUnderAttack(myKingRow + i, myKingCol + j, myTeamNum)) {//if new row, col is not underattack
//                                System.out.println("check isunderattack works");
                                return false;
                            }
                        }
                    }
                }
            }
//            System.out.println(Arrays.toString(whitePieceArray));
//            System.out.println(Arrays.toString(blackPieceArray));
            System.out.println("in ceckmate");
            System.out.println(canKingRun);
            //king can't run away
            if (! canKingRun){
                System.out.println("we really in");
                boolean canBeTaken = false;
                ArrayList<Piece> piecesAttackingKing = new ArrayList<>();
                int countForCanBeTaken = 0;
                int opponentPieceRow = 0;
                int opponentPieceCol = 0;
//                System.out.println("bofore big loop");
//                System.out.println(Arrays.toString(whitePieceArray));
//                System.out.println(Arrays.toString(blackPieceArray));
                for (int i = 0; i < opponentPieces.length; i++){
//                    System.out.println( "start of loop" );
                    if (opponentPieces[i] != null || opponentPieces[i] != NO_PIECE){
//                        System.out.println("row col of none null piece "+opponentPieces[i] +", "=opponentPieces[i]);
                        opponentPieceRow = opponentPieces[i].getRow();
                        opponentPieceCol = opponentPieces[i].getCol();
//                        System.out.println("not null piece");
                        if (opponentPieces[i] instanceof Bishop){
//                            System.out.println("we in bish");
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                            if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                                countForCanBeTaken += 1;
                                piecesAttackingKing.add(opponentPieces[i]);
                            }
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                        } else if (opponentPieces[i] instanceof King) {
//                            System.out.println("we in king");
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                            if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
//                                System.out.println("checking king in checkmate");
                                piecesAttackingKing.add(opponentPieces[i]);
                            }
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                        } else if (opponentPieces[i] instanceof Knight) {
//                            System.out.println("we in knight");
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                            if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                                piecesAttackingKing.add(opponentPieces[i]);
                            }
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                        }else if (opponentPieces[i] instanceof Pawn){
//                            System.out.println("we in pawn");
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                            if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                                piecesAttackingKing.add(opponentPieces[i]);
                            }
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                        } else if (opponentPieces[i] instanceof Queen) {
//                            System.out.println("we in queen");
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                            if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                                countForCanBeTaken += 1;
                                piecesAttackingKing.add(opponentPieces[i]);
//                                System.out.println("hi again");
                            }
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                        } else if (opponentPieces[i] instanceof Rook) {
//                            System.out.println("we in rook");
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                            if (opponentPieces[i].isValid(opponentPieceRow, opponentPieceCol, myKingRow, myKingCol, game, true)){
                                countForCanBeTaken += 1;
                                piecesAttackingKing.add(opponentPieces[i]);
                            }
//                            System.out.println(Arrays.toString(whitePieceArray));
//                            System.out.println(Arrays.toString(blackPieceArray));
                        }
                    }
                }
//                System.out.println( "done big for loop" );
//                System.out.println(Arrays.toString(whitePieceArray));
//                System.out.println(Arrays.toString(blackPieceArray));
//                System.out.println(piecesAttackingKing.size());
//                for (int i = 0; i < piecesAttackingKing.size(); i++) {
//                    System.out.println(piecesAttackingKing.get(i));
//                }
//                System.out.println(piecesAttackingKing.get(0).getRow()+","+piecesAttackingKing.get(0).getCol());
                boolean doubleCheckCanBlockAttack = true;
                boolean countVaildBlock = false;
//                System.out.println(countForCanBeTaken+" the count");
                if (countForCanBeTaken == 1){
                    countVaildBlock = true;
                }
//                System.out.println(piecesAttackingKing.size());
                if (piecesAttackingKing.size() > 1){//funny size
//                    System.out.println("here.");
                    doubleCheckCanBlockAttack = false;
                }
                System.out.println("rlly in here");

//                System.out.println(doubleCheckCanBlockAttack && countVaildBlock);
//                System.out.println(doubleCheckCanBlockAttack);
//                System.out.println(countVaildBlock);

                if (doubleCheckCanBlockAttack && countVaildBlock){
                    int deltaColToKing;
                    int deltaRowToKing;
                    for (int i = 0; i < piecesAttackingKing.size(); i++){
//                        System.out.println("this is i this is i this is i this is i this is i "+i);
                        deltaColToKing = Math.abs(piecesAttackingKing.get(i).getCol() - myKingCol);
                        deltaRowToKing = Math.abs(piecesAttackingKing.get(i).getRow() - myKingRow);
//                        System.out.println(deltaColToKing+" "+deltaRowToKing);
                        if (deltaColToKing == 1 || deltaRowToKing == 1){
                            countVaildBlock = false;
                        }
                    }
                }
//                System.out.println(piecesAttackingKing.size());
//                System.out.println("start of can we take it");
                boolean itbreak = false;
                for (int i = 0; i < myTeam.length; i++){
                    for (int j = 0; j < piecesAttackingKing.size(); j++){
                        if (myTeam[i] != null || myTeam[i] != NO_PIECE){
//                            System.out.println("not nulll");
//                            if (myTeam[i] instanceof King){
                                System.out.println();
                                if (myTeam[i].isValid(myTeam[i].getRow(), myTeam[i].getCol(), piecesAttackingKing.get(j).getRow(), piecesAttackingKing.get(j).getCol(), game, true)){
//                                    System.out.println("yay");
                                    canBeTaken = true;
                                    itbreak = true;
                                    break;
                                }
//                            }
                        }
                    }
                    if (itbreak){
                        break;
                    }
                }
                //new
                if(!piecesAttackingKing.isEmpty()){
                    if (piecesAttackingKing.size() == 1){
                        if (canBeTaken || (doubleCheckCanBlockAttack && countVaildBlock)){
                            return false;
                        }else {
                            return true;
                        }
                    }else {
                        return true;
                    }
                    //new
                }else{
                    return false;
                }

            }else {
                return false;
            }
        }
        if (myTeamHasKing){
            return false;
        }else {
            return true;
        }
    }

    protected boolean isDraw() {
//        System.out.println("drawdrawdrawdrawdrawdrawdraw");
        int whiteKingCount = 0;
        int blackKingCount = 0;

        int whiteKnights = 0;
        int blackKnights = 0;

        int whiteBishopWhite = 0;
        int whiteBishopBlack = 0;
        int blackBishopWhite = 0;
        int blackBishopBlack = 0;

        int whiteOtherPieces = 0;
        int blackOtherPieces = 0;
//        System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println(Arrays.toString(blackPieceArray));

        // for white
        for (ChessPiece piece : whitePieceArray) {
//            System.out.println(piece);
            if (piece instanceof King) {
                whiteKingCount++;
            } else if (piece instanceof Knight) {
                whiteKnights++;
            } else if (piece instanceof Bishop) {
                int color = (piece.getRow() + piece.getCol()) % 2;
                if (color == 0) {
                    whiteBishopWhite++;
                } else {
                    whiteBishopBlack++;
                }
            } else if (piece instanceof Queen || piece instanceof Rook || piece instanceof Pawn) {
                whiteOtherPieces++;
            }
        }
//        System.out.println(whiteOtherPieces);

        for (ChessPiece piece : blackPieceArray) {
            if (piece instanceof King) {
                blackKingCount++;
            } else if (piece instanceof Knight) {
                blackKnights++;
            } else if (piece instanceof Bishop) {
                int color = (piece.getRow() + piece.getCol()) % 2;
                if (color == 0) {
                    blackBishopWhite++;
                } else {
                    blackBishopBlack++;
                }
            } else if (piece instanceof Queen || piece instanceof Rook || piece instanceof Pawn) {
                blackOtherPieces++;
            }
        }

        boolean whiteInsufficient =
                whiteKingCount == 1 &&
                        whiteOtherPieces == 0 &&
                        (
                                (whiteKnights == 0 && whiteBishopWhite == 0 && whiteBishopBlack == 0) ||

                                        (whiteKnights == 1 && whiteBishopWhite == 0 && whiteBishopBlack == 0) ||

                                        (whiteKnights == 0 && (
                                                (whiteBishopWhite == 1 && whiteBishopBlack == 0) ||
                                                        (whiteBishopBlack == 1 && whiteBishopWhite == 0)

                                        )) ||

                                        (whiteKnights == 0 && (
                                                (whiteBishopWhite >= 2 && whiteBishopBlack == 0) ||
                                                        (whiteBishopBlack >= 2 && whiteBishopWhite == 0)
                                        ))
                        );

        boolean blackInsufficient =
                blackKingCount == 1 &&
                        blackOtherPieces == 0 &&
                        (
                                (blackKnights == 0 && blackBishopWhite == 0 && blackBishopBlack == 0) ||

                                        (blackKnights == 1 && blackBishopWhite == 0 && blackBishopBlack == 0) ||

                                        (blackKnights == 0 && (
                                                (blackBishopWhite == 1 && blackBishopBlack == 0) ||
                                                        (blackBishopBlack == 1 && blackBishopWhite == 0)

                                        )) ||

                                        (blackKnights == 0 && (
                                                (blackBishopWhite >= 2 && blackBishopBlack == 0) ||
                                                        (blackBishopBlack >= 2 && blackBishopWhite == 0)
                                        ))
                        );


        ArrayList<String> moveList = GameModel.getMoveList();

        boolean whiteMadeFiftyMoves = false;
        boolean blackMadeFiftyMoves = false;


        if (moveList.size() >= 50 && whiteKingCount == 1) {
            int nonPawnMoveCount = 0;

            for (int i = 0; i < moveList.size(); i++) {
                if (i % 2 == 0) {
                    String move = moveList.get(i);

                    if (!move.contains("P") && !move.contains("x")) {
                        nonPawnMoveCount++;
                    } else {
                        nonPawnMoveCount = 0;
                    }

                    if (nonPawnMoveCount == 50) {
                        whiteMadeFiftyMoves = true;
                        break;
                    }
                }
            }
        }

        if (moveList.size() >= 50 && blackKingCount == 1) {
            int nonPawnMoveCount = 0;

            for (int i = 1; i < moveList.size(); i++) {
                if (i % 2 == 1) {
                    String move = moveList.get(i);

                    if (!move.contains("P") && !move.contains("x")) {
                        nonPawnMoveCount++;
                    } else {
                        nonPawnMoveCount = 0;
                    }

                    if (nonPawnMoveCount == 50) {
                        blackMadeFiftyMoves = true;
                        break;
                    }
                }
            }
        }
        boolean drawByThreefoldRepetition = false;

        if (blackKingCount == 1 && whiteKingCount == 1 && moveList.size() >= 6) {
            // case 1: WBWBWB
            for (int i = 0; i + 5 < moveList.size(); i += 2) {//why add 2
                String w1 = moveList.get(i);
                String b1 = moveList.get(i + 1);
                String w2 = moveList.get(i + 2);
                String b2 = moveList.get(i + 3);
                String w3 = moveList.get(i + 4);
                String b3 = moveList.get(i + 5);

                if (w1.equals(w2) && w1.equals(w3) & b1.equals(b2) && b1.equals(b3)) {
                    drawByThreefoldRepetition = true;
                    break;
                }
            }

            // case2: BWBWBW
            for (int i = 1; i + 5 < moveList.size(); i += 2) {//why add 2
                String b1 = moveList.get(i);
                String w1 = moveList.get(i + 1);
                String b2 = moveList.get(i + 2);
                String w2 = moveList.get(i + 3);
                String b3 = moveList.get(i + 4);
                String w3 = moveList.get(i + 5);

                if (b1.equals(b2) && b1.equals(b3) && w1.equals(w2) && w1.equals(w3)) {
                    drawByThreefoldRepetition = true;
                    break;
                }
            }
        }

        boolean drawByInsufficientMaterial = whiteInsufficient && blackInsufficient;
        boolean drawByFiftyMoveRule = whiteMadeFiftyMoves || blackMadeFiftyMoves;
//        System.out.println("draw stuff");
//        System.out.println(drawByInsufficientMaterial);
//        System.out.println(drawByFiftyMoveRule);
//        System.out.println(drawByThreefoldRepetition);
        return drawByInsufficientMaterial || drawByFiftyMoveRule || drawByThreefoldRepetition;
    }

    protected boolean isStalemate() {
       // System.out.println("stalestalestalestalestalestalestale");
        if (isTeamInStalemate(whitePieceArray, TEAM_1)) {
            return true;
        }
        if (isTeamInStalemate(blackPieceArray, TEAM_2)) {
            return true;
        }
        return false;
    }

    private boolean isTeamInStalemate(ChessPiece[] teamPieces, long teamOwnerID) {
        int whiteOtherPieceCount = 0;
        int blackOtherPieceCount = 0;
        for (ChessPiece piece : whitePieceArray) {
            if (!(piece == NO_PIECE)) {
                if (!(piece instanceof King)){
                    whiteOtherPieceCount++;
                }
            }
        }
        for (ChessPiece piece : blackPieceArray) {
            if (!(piece == NO_PIECE)) {
                if (!(piece instanceof King)){
                    blackOtherPieceCount++;
                }
            }
        }
        if (whiteOtherPieceCount == 0 && blackOtherPieceCount == 0){
            return true;
        }
        ChessPiece king = (ChessPiece) NO_PIECE;//talk about this
        for (ChessPiece piece : teamPieces) {
            if (piece instanceof King) {
                king = piece;
                break;
            }
        }
        if (king == NO_PIECE) {
            return false;
        }
        int kingRow = king.getCol();
        int kingCol = king.getRow();
        if (isUnderAttack(kingRow, kingCol, teamOwnerID)) {
            return false;
        }
        for (ChessPiece piece : teamPieces) {
            if (piece == NO_PIECE) {
                continue;
            }
            int row = piece.getRow();
            int col = piece.getCol();
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLUMNS; c++) {
                    if (piece instanceof King && ! isUnderAttack(kingRow, kingCol, teamOwnerID)) {
                        continue;
                    }
                    if (piece.isValid(row, col, r, c, this, true)) {
                        return false;
                    }
                }
            }
        }
        return true; //no valid move found, then stalemate
    }

    /**
     * Checks if a location is under attack.
     * @param row row position
     * @param col column position
     * @param ownerID ID of team which would be defending
     * @return True, iff a piece belonging to the defending ID would be able to be attacked at that position.
     */
    protected boolean isUnderAttack(int row, int col, long ownerID) {
//        System.out.println("Goes in isUnderAttackWith: row:" + row + ", col: " + col + ", ownerID: " + ownerID);
//        System.out.println(getPieceAt( row, col ));
        ChessPiece[] opponentPieces;
        if (TEAM_1 == ownerID) {
//            System.out.println("Opponents pieces are black");
//            System.out.println("Opp Pieces: \n"+ Arrays.toString( blackPieceArray ) );
            opponentPieces =  blackPieceArray;
        }else {
//            System.out.println("Opponents pieces are white");
//            System.out.println("Opp Pieces: \n"+ Arrays.toString( whitePieceArray ) );
            opponentPieces = whitePieceArray;
        }
        //System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println("Loop of opponents pieces" );
        for (ChessPiece piece : opponentPieces) {
//            System.out.println(piece);

            if (piece == NO_PIECE || piece == null) {
                continue;
            }
            if (piece instanceof King) {
//                System.out.println("The king is found, however he does not count as a piece");
                continue;
            }
            // Logic for finding a square
//            System.out.println("==============================");
//            System.out.println(row);
//            System.out.println(col);
//            System.out.println(getPiamieceAt(row, col));
            if (isCP(piece.getRow(), piece.getCol(), row, col, this)) {
//                System.out.println("There is a clear path from piece: " + piece +"to: row: "+ row+ "col: " + col);
               // System.out.println(piece);
                return true;
            }
        }
        return false;
    }

    public boolean isCP(int fromRow, int fromCol, int toRow, int toCol, ChessModel game) {

//        System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println(Arrays.toString(blackPieceArray));
        if (isValidCoordinate(fromRow, fromCol)) {
            if (getPieceAt(fromRow, fromCol) instanceof Pawn) {
                Pawn pawn = (Pawn) getPieceAt(fromRow, fromCol);
//                if (!pawn.isFirstMove()) {
                    int direction;
                    if (pawn.getOwnerID() == TEAM_1) {
                        direction = -1;
                    } else {
                        direction = 1;
                    }

//                    System.out.println("Into is valid");
                    if (isValidCoordinate(fromRow + direction, fromCol + 1)) {
                        if (getPieceAt(fromRow + direction, fromCol + 1) instanceof King) {
                            return true;
                        }
                    }
                    if (isValidCoordinate(fromRow + direction, fromCol - 1)) {
                        if (getPieceAt(fromRow + direction, fromCol - 1) instanceof King) {
                            return true;
                        }
                    }
                    return false;
            } else if (getPieceAt(fromRow, fromCol) instanceof Knight) {
//                System.out.println("Horse");
//                System.out.println(fromRow + " " + fromCol);
                    // up left
                    if(isValidCoordinate(fromRow - 2, fromCol - 1)){
//                        System.out.println("111111111111");
                        if (getPieceAt(fromRow -2, fromCol -1) instanceof King) {
                            return true;
                        }
                    }
                    // up right
                    if(isValidCoordinate(fromRow - 2, fromCol + 1)){
//                        System.out.println("222222222222");
                        if (getPieceAt(fromRow -2, fromCol +1) instanceof King) {
                            return true;
                        }
                    }
                    // down left
                    if(isValidCoordinate(fromRow + 2, fromCol - 1)){
//                        System.out.println("333333333333");
                        if (getPieceAt(fromRow +2, fromCol -1) instanceof King) {
                            return true;
                        }
                    }
                    // down right
                    if(isValidCoordinate(fromRow + 2, fromCol + 1)){
//                        System.out.println("444444444444");
                        if (getPieceAt(fromRow +2, fromCol +1) instanceof King) {
                            return true;
                        }
                    }
                    // up left
                    if(isValidCoordinate(fromRow - 1, fromCol - 2)){
//                        System.out.println("55555555555555");
                        if (getPieceAt(fromRow -1, fromCol -2) instanceof King) {
                            return true;
                        }
                    }
                    // down left
                    if(isValidCoordinate(fromRow + 1, fromCol- 2)){
//                        System.out.println("6666666666666");
                        if (getPieceAt(fromRow +1, fromCol -2) instanceof King) {
                            return true;
                        }
                    }
                    // up right
                    if(isValidCoordinate(fromRow - 1, fromCol + 2)){
//                        System.out.println("77777777777777");
                        if (getPieceAt(fromRow -1, fromCol +2) instanceof King) {
                            return true;
                        }
                    }
                    // down right
                    if(isValidCoordinate(fromRow + 1, fromCol + 2)){
//                        System.out.println("88888888");
                        if (getPieceAt(fromRow +1, fromCol +2) instanceof King) {
                            return true;
                        }
                    }

                return false;
            } else {
//                  System.out.println(getPieceAt(fromRow, fromCol));
                int deltaRow = toRow - fromRow;
                int deltaCol = toCol - fromCol;
                int rowStep = 0, colStep = 0;
                if(deltaRow < 0) rowStep = -1;
                if(deltaRow > 0) rowStep = 1;
                if(deltaCol < 0) colStep = -1;
                if(deltaCol > 0) colStep = 1;


                boolean isDiagonal = false;
                if (deltaRow != 0 && deltaCol != 0) {
                    isDiagonal = Math.abs(deltaRow) == Math.abs(deltaCol);
                }

                boolean isHorizontal = deltaRow == 0 && deltaCol != 0;
                boolean isVertical = deltaCol == 0 && deltaRow != 0;


                if (!(isDiagonal || isHorizontal || isVertical)) {
//                    System.out.println("we in clearpath");
                    return false;
                }

                int row = fromRow + rowStep;
                int col = fromCol + colStep;

                while (row != toRow || col != toCol) {//does this ever run //talk about this
                    ChessPiece piece = (ChessPiece) game.getPieceAt(row, col);
                    // If there is a piece, and it's not the King, the path is blocked
                    if (piece != NO_PIECE && !(piece instanceof King)) {
                        return false;
                    }
                    row += rowStep;
                    col += colStep;
                }
//        System.out.println(Arrays.toString(whitePieceArray));
//        System.out.println(Arrays.toString(blackPieceArray));
                return true;
            }
        }
        return false;
    }
}