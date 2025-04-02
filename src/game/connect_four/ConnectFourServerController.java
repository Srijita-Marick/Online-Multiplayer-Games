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
    //TODO NETWORKING these are what we would like to pass back to ClientServer
    //TODO Piece[][] board, long playerID, int gameOver)

    /**
     * This function calls the functions from ConnectFourGameModel that are relevant to placing a piece
     * @param row takes an int that is the row of the board
     * @param col takes an int that is the col of the board
     * @return a Map object that stores the action, playerID and newest board
     */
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
        //initialize dictionary;
        dictionary.put( array, model.getBoard() );
        //Logic for placing a red piece
        if(getCurrentPlayer().ownerID() == TEAM_1){
            if(!model.checkFull(col)) {
                //Create a new piece if the column isn't full
                int newRow = model.dropPiece(col);
                RedCircle piece = new RedCircle( newRow, col );
                model.placePiece(newRow, col, piece  );
                if( checkWin(piece)){
                    action = 1;
                    playerID = returnWinner();
                    array[0] = action;
                    array[1] = playerID;
                    dictionary.put(array, model.getBoard());
                    playing = false;
                    return dictionary;
                }
                else if (model.draw()) {
                    action = 3; // action
                    playerID = 0; //no winner
                    array[0] = action;
                    array[1] = playerID;
                    playing = false;
                    return dictionary;
                }
                else{
                    playerID = updateTurn(); //Send back the next turn player's ID
                    array[1] = playerID;
                    dictionary.put(array, model.getBoard());
                    return dictionary;
                }
            }
            else{
                //Send back error
                array[0] = 2; //This row column is full
                array[1] = getCurrentPlayer().playerID();  //Still the same players turn
                dictionary.put(array, model.getBoard());
                return dictionary;
            }
        }
        //Logic for placing a blue piece
        else{
            if(!model.checkFull(col)) {
                int newRow = model.dropPiece(col);
                BlueCircle piece = new BlueCircle(newRow,col);
                if( checkWin(piece)){
                    action = 1; // Current player has won
                    playerID = returnWinner(); // return winner ID
                    array[0] = action;
                    array[1] = playerID;
                    dictionary.put(array, model.getBoard());
                    playing = false;
                    return dictionary;
                } else if (model.draw()) {
                    action = 3; // action 3 for draw
                    playerID = 0; //no winner id since it a draw
                    array[0] = action;
                    array[1] = playerID;
                    playing = false;
                    return dictionary;
                } else{
                    playerID = updateTurn(); //Send back the next turn player's ID
                    array[1] = playerID;
                    dictionary.put(array, model.getBoard());
                    return dictionary;
                }
            }else{
                //Send back error

                array[0] = 2;  //This row column is full
                array[1] = getCurrentPlayer().playerID();  //Still the same players turn
                dictionary.put(array, model.getBoard());
                return dictionary;
            }
        }
    }

    /**
     * This function calls all the win check functions from the ConnectFourGameModel
     * @param piece takes in the newest piece to check for a win
     * @return boolean true or false;
     */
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

    /**
     * This function is used to return the winners player ID
     * @return long player ID
     */
    private long returnWinner(){
        return getCurrentPlayer().playerID();
    }
    /**
     * This function is used to check if it is the right p turn
     * @return long of new player ID
     */
    private boolean turn(long playerID) {
        if(getCurrentPlayer().playerID() == playerID){
            return true;
        }
        return false; // change
    }

    /**
     * This function is used to update the player turn
     * @return long of new player ID
     */
    private long updateTurn() {
        if (players.getFirst().playerID() == getCurrentPlayer().playerID()){
            return players.getLast().playerID();
        }else{
            return players.getFirst().playerID();
        }
    }

    /**
     * This function is for when we receive data that a player has pressed the forfeit button
     * @return long of the other player's ID to show that the other player won
     */
    private long forfeit(){
        //whatever the lose outcome int is
        int count = -1; //initiate this value
        for (int i = 0; i < players.size() ; i++) {
            if (players.get( i ).playerID() != getCurrentPlayer().playerID()) {
                 //lose
                count = i; // get correct ID of winner
            }
        }
        return players.get(count).playerID();
    }

    /**
     * This is to add a player to the game
     * @param playerID takes in a long of that players ID
     */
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
    /**
     * This is to remove a player to the game
     * @param playerID takes in a long of that players ID
     */
    @Override
    public void removePlayer(long playerID) {
        for (int i = 0; i < players.size() ; i++) {
            if(players.get(i).playerID() == playerID){
                players.remove(i);
            }
        }
    }

    /**
     * This function is for the other code to access the game, basically the game loop that is calls all the logic
     * @param inputArray this is a long array that passes the playerID of the player trying to interact with the game,
     * what they are trying to do (play or forfeit) and the position if they are trying to place a piece
     * @return Map<long[], Piece[][]> this returns an array of a playerID, and an action for GUI to make on the clients side,
     * as well as the updated board
     */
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
            if(turn(playerID)){
                updateTurn();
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
            playerID = forfeit();
            action = 1;
            array[0] = action;
            array[1] = playerID;
            dictionary.put(array,model.getBoard());
            return dictionary;
        }
        return dictionary;

    }

}
