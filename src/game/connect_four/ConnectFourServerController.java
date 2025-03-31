package game.connect_four;

import game.GameServerController;
import game.Piece;
import game.PlayerController;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;

import static game.connect_four.ConnectFourPiece.TEAM_1;


public class ConnectFourServerController extends GameServerController {
    //This is recommended might change
    public ConnectFourServerController() {
        super(new ConnectFourModel(), 2);
    }
    // Maybe rethink this implementation
    public int receivePacket(int[] input, long playerID){
        // This function deals with the information that will be received,
        // TODO so NETWORKING this is where you send the information to us from client,
        //perhaps we return a hashmap???
        int action = input[0];
        int row = input[1];
        int col = input[2];
        if (action == 0){
            //forfeit game
            forfeit();
            //same board but player id for winner
            return 1; //TODO how to fix this cuz right now this is a win but this is for if someone forfeited
        }
        else //(action == 1)
        {
            //place piece and check for win
            return placePiece( row, col );
            //return board and if player id of winner
        }

    }
    //TODO if you guys just want to call our other functions instead that would work better
    //TODO NETWORKING these are what we would like to pass back to ClientServer but we do not need this function
    //TODO Piece[][] board, long playerID, int gameOver)
    private boolean checkWin(Piece piece){
        ConnectFourModel model = (ConnectFourModel) this.model;
        if(model.winRow( piece )){
            //set these to whatever win is
            //getCurrentPlayer().setGameOutcome( 1 );
            return true;
        } else if (model.winColumn( piece )) {
            return true;
        } else if (model.winforwardDiagonal( piece )) {
            return true;
        } else if (model.winBackwardDiagonal( piece )) {
            return true;
        }
        return false;
    }
    private long returnWinner(){
        return getCurrentPlayer().getPlayerID();
    }
    private int placePiece(int row, int col){
        //When passing back information through the server the last piece of data is the game state,
        // 0 is continue playing
        // 1 is game has been won
        // 2 is there was an error with the move
        // 3 is draw
        // 4 is not the right players turn

        // Somehow needs to get what class of pieces this player has
        ConnectFourModel model = (ConnectFourModel) this.model;
        if(getCurrentPlayer().getOwnerID() == TEAM_1){
            if(!model.checkFull(col)) {
                int newRow = dropPiece(col);
                RedCircle piece = new RedCircle( newRow, col );
                if( checkWin(piece)){
                    return 1;
                } else if (draw()) {
                    return 3;
                } else{
                    return 0;
                }
            }else{
                //Send back error
                //This row column is full
                return 2;
            }
        }

        else{
            if(!model.checkFull(col)) {
                int newRow = dropPiece(col);
                BlueCircle piece = new BlueCircle(newRow,col);
                if( checkWin(piece)){
                    return 1; //And ID of checkWinner
                } else if (draw()) {
                    return 3; // -1 no winner
                } else{
                    return 0; //ID of new turn
                }
            }else{
                //send back error
                return 2;
            }
        }
    }
    private int dropPiece(int col){
        //The logic of playing a piece
        return 0; //for now, should return the row number
    }
    private long forfeit(){
        //whatever the lose outcome int is
        int count = -1; //initiate this value
        for (int i = 0; i < players.size() ; i++) {
            if (players.get( i ).getPlayerID() != getCurrentPlayer().getPlayerID()) {
                players.get( i ).setGameOutcome( 1 ); //lose
                count = i; // get correct ID of winner
            }
        }
        getCurrentPlayer().setGameOutcome( 0 );
        return players.get(count).getPlayerID();
        // other players id
    }

    @Override
    public void addPlayer(long playerID) {
        if(players.isEmpty()) {
            PlayerController player = new PlayerController( playerID, 1 );
            this.players.add(player);
        }
        else if(!players.isFull()){
            PlayerController player = new PlayerController( playerID, 2 );
            this.players.add(player);
        }

    }

    @Override
    public void removePlayer(long playerID) {
        for (int i = 0; i < players.size() ; i++) {
            if(players.get(i).getPlayerID() == playerID){
                players.remove(i);
            }
        }
    }

    @Override
    public void gameInit() {

    }

    @Override
    public void gameEnd() {
    }

    @Override
    public void gameLoop() {
        // Call all the game functions, (Maybe)
    }

    //ConnectFourModel model = new ConnectFourModel(7,6, Piece.class );
    //Take input, add piece and call check functions, return board//print string??
    //TODO CHECKTURN
}
