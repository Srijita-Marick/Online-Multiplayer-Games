package game.connect_four;

import game.GameServerController;
import game.Piece;
import game.PlayerController;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;

import java.util.HashMap;
import java.util.Map;

import static game.connect_four.ConnectFourPiece.TEAM_1;


public class ConnectFourServerController extends GameServerController {
    //This is recommended might change
    public ConnectFourServerController() {
        super(new ConnectFourModel(), 2);
    }
    // Maybe rethink this implementation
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
    private  Map<long[], Piece[][]> placePiece(int row, int col){
        //When passing back information through the server the last piece of data is the game state,
        // 0 is continue playing
        // 1 is game has been won
        // 2 is there was an error with the move
        // 3 is draw
        // 4 is not the right players turn

        // Somehow needs to get what class of pieces this player has
        ConnectFourModel model = (ConnectFourModel) this.model;
        //Set up dictionary to return
        Map<long[], Piece[][]> dictionary = new HashMap<>();
        int action = 0; // Default action to send back
        long playerID = 0; // whichever ID we want at the end
        //Make the array with the gamestate and playerID;
        long[] array = {action, playerID};
        //initialize it;
        dictionary.put( array, model.getBoard() );
        if(getCurrentPlayer().getOwnerID() == TEAM_1){
            if(!model.checkFull(col)) {
                int newRow = dropPiece(col);
                RedCircle piece = new RedCircle( newRow, col );
                model.placePiece(newRow, col, piece  );
                if( checkWin(piece)){
                    array[0] = 1;
                    array[1] = getCurrentPlayer().getPlayerID();
                    dictionary.put(array, model.getBoard());
                    return dictionary;
                } else if (draw()) {
                    array[0] = 3;
                    array[1] = 0;
                    dictionary.put(array, model.getBoard());
                    return dictionary;
                } else{

                    array[0] = 0;
                    array[1] = 0; //wrong
                    dictionary.put(array, model.getBoard());
                    return dictionary;
                }
            }else{
                //Send back error
                //This row column is full
                array[0] = 2;
                array[1] = turnId();
                dictionary.put(array, model.getBoard());
                return dictionary;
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
    public  Map<long[], Piece[][]>gameLoop() {
        // Call all the game functions, (Maybe)
    }

    //ConnectFourModel model = new ConnectFourModel(7,6, Piece.class );
    //Take input, add piece and call check functions, return board//print string??
    //TODO CHECKTURN
}
