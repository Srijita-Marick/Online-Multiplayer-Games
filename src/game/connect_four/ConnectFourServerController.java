package game.connect_four;

import game.GameServerController;
import game.Piece;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;

import static game.connect_four.ConnectFourPiece.TEAM_1;


public class ConnectFourServerController extends GameServerController {
    //This is recommended might change
    public ConnectFourServerController() {
        super(new ConnectFourModel(), 2);
    }
    // Maybe rethink this implementation
    public void receivePacket(int[] input, long playerID){
        // This function deals with the information that will be sent,
        // TODO so NETWORKING this is where you send the information from client
        int action = input[0];
        int row = input[1];
        int col = input[2];
        if(action == 0){
            //forfeit game
            //forfeit();
            //same board but player id for winner
        }
        else if(action == 1){
            //place piece and check for win
            placePiece( row, col );
            long id = returnWinner();
            //return board and if player id of winner
        }

    }
    public void sendPacket(Piece[][] board, long playerID, int gameOver){
        //TODO NETWORKING THIS is where you will get information from to send it, however you would like

    }
    private void checkWin(Piece piece){
        ConnectFourModel model = (ConnectFourModel) this.model;
        if(model.winRow( piece )){
            //set these to whatever win is
            getCurrentPlayer().setGameOutcome( 1 );
        } else if (model.winColumn( piece )) {
            getCurrentPlayer().setGameOutcome( 1 );
        } else if (model.winforwardDiagonal( piece )) {
            getCurrentPlayer().setGameOutcome( 1 );
        } else if (model.winBackwardDiagonal( piece )) {
            getCurrentPlayer().setGameOutcome( 1 );
        }
        //call returnWinner to get player Id
    }
    private long returnWinner(){
        return getCurrentPlayer().getPlayerID();
    }
    private void placePiece(int row, int col){
        // Somehow needs to get what class of pieces this player has
        if(getCurrentPlayer().getOwnerID() == TEAM_1){
            RedCircle piece = new RedCircle(row,col);
        }
        else{
            BlueCircle piece = new BlueCircle(row,col);
        }

    }
    private long forfeit(){
        //whatever the lose outcome int is
        getCurrentPlayer().setGameOutcome( 0 );
        // other players id
        return 0;
    }

    @Override
    public void addPlayer(long playerID) {

    }

    @Override
    public void removePlayer(long playerID) {

    }

    @Override
    public void startGame() {

    }

    @Override
    public void endGame() {

    }

    @Override
    public void handleInput() {

    }

    //ConnectFourModel model = new ConnectFourModel(7,6, Piece.class );
    //Take input, add piece and call check functions, return board//print string??

}
