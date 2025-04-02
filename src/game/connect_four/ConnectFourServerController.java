package game.connect_four;

import game.GameServerController;
import game.Piece;
import game.PlayerController;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;
import game.tic_tac_toe.TicTacToeModel;

import java.util.HashMap;
import java.util.Map;

import static game.connect_four.ConnectFourPiece.TEAM_1;
import static game.tic_tac_toe.TicTacToeModel.TEAM_2;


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
        return getCurrentPlayer().playerID();
    }
    private Map<long[], Piece[][]> placePiece(int row, int col){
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
        //Make the array with the game state and playerID;
        long[] array = {action, playerID};
        //initialize it;
        dictionary.put( array, model.getBoard() );
        if(getCurrentPlayer().ownerID() == TEAM_1){
            if(!model.checkFull(col)) {
                int newRow = model.dropPiece(col);
                RedCircle piece = new RedCircle( newRow, col );
                model.placePiece(newRow, col, piece  );
                if( checkWin(piece)){
                    array[0] = 1;
                    array[1] = returnWinner();
                    dictionary.put(array, model.getBoard());
                    playing = false;
                    return dictionary;
                } else if (model.draw()) {
                    array[0] = 3; // action
                    array[1] = 0; //no winner
                    playing = false;
                    return dictionary;
                } else{

                    array[0] = 0;
                    array[1] = updateTurn(); //wrong

                    dictionary.put(array, model.getBoard());
                    return dictionary;
                }
            }else{
                //Send back error
                //This row column is full
                array[0] = 2;
                array[1] = getCurrentPlayer().playerID();
                dictionary.put(array, model.getBoard());
                return dictionary;
            }
        }

        else{
            if(!model.checkFull(col)) {
                int newRow = model.dropPiece(col);
                BlueCircle piece = new BlueCircle(newRow,col);
                if( checkWin(piece)){
                    return dictionary; //And ID of checkWinner
                } else if (model.draw()) {
                    return dictionary; // -1 no winner
                } else{
                    return dictionary; //ID of new turn
                }
            }else{
                //send back error
                return dictionary;
            }
        }
    }
    /*

    */
    private long updateTurn() {
        if (players.getFirst().playerID() == getCurrentPlayer().playerID()){
            return players.getLast().playerID();
        }else{
            return players.getFirst().playerID();
        }
         //TODO
    }

    private Map<long[], Piece[][]> forfeit(){
        //whatever the lose outcome int is
        int count = -1; //initiate this value
        for (int i = 0; i < players.size() ; i++) {
            if (players.get( i ).playerID() != getCurrentPlayer().playerID()) {
                 //lose
                count = i; // get correct ID of winner
            }
        }
        Map<long[], Piece[][]> dictionary = new HashMap<>();
        int action = 1; // Default action to send back
        long playerID = players.get(count).playerID(); // whichever ID we want at the end
        //Make the array with the gamestate and playerID;
        long[] array = {action, playerID};
        //initialize it;
        dictionary.put( array, model.getBoard() );
        return dictionary;
        //getCurrentPlayer().setGameOutcome( 0 );

        // other players id
    }

    @Override
    public void addPlayer(long playerID) {
        if (players.size() >= 2) {
            throw new IllegalStateException("No more players may join the game.");
        }
        long team;
        if (players.size() % 2 == 0) {
            team = TEAM_1;
        } else {
            team = TEAM_2;
        }
        PlayerController player = new PlayerController(playerID, team);
        if (players.contains(player)) {
            throw new IllegalStateException("Player already joined.");
        }
        players.add(player);

    }

    @Override
    public void removePlayer(long playerID) {
        for (int i = 0; i < players.size() ; i++) {
            if(players.get(i).playerID() == playerID){
                players.remove(i);
            }
        }
    }

    @Override
    public  Map<long[], Piece[][]> handleInput(long[] inputArray) {
        // Call all the game functions, (Maybe)
        Map<long[], Piece[][]> dictionary = new HashMap<>();
        int action = 0; // Default action to send back
        long playerID =inputArray[0];; // whichever ID we want at the end
        //Make the array with the gamestate and playerID;
        long[] array = {action, playerID};
        //initialize it;
        dictionary.put( array, model.getBoard() );
        if(inputArray[1] == 0){ // Normal input meaning the player has not pressed forfeit
            int row = (int) inputArray[2];
            int col = (int) inputArray[3];
            if(turn()){
                return placePiece( row,col );
            }
            else{
                //wasnt their turn
                action = 4;
                array[0] = action;
                dictionary.put(array,model.getBoard());
                return dictionary;
            }

        }
        else if(inputArray[1] == 1){
            //player has pressed forfeit
            return forfeit();
        }
        return dictionary;

    }

    private boolean turn() {
        return false; // change
    }

    //ConnectFourModel model = new ConnectFourModel(7,6, Piece.class );
    //Take input, add piece and call check functions, return board//print string??
    //TODO CHECKTURN
}
