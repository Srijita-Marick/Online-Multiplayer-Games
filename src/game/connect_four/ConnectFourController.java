package game.connect_four;

import game.GameController;
import game.GameModel;
import game.Piece;
import game.connect_four.pieces.BlueCircle;
import game.connect_four.pieces.RedCircle;


public class ConnectFourController extends GameController {
    //This is recommended might change
    public ConnectFourController(ConnectFourModel model) {
        super( model, 2 );
    }
    // Maybe rethink this implementation
    public void checkWin(Piece piece){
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
    public long returnWinner(){
        return getCurrentPlayer().getPlayerID();
    }
    public void placePiece(int row, int col){
        // Somehow needs to get what class of pieces this player has
        getCurrentPlayer();
        if(model.getAllowedPieceClass() == RedCircle.class){
            RedCircle piece = new RedCircle(row,col, 'R', getCurrentPlayer().getPlayerID() );
        }
        else{
            BlueCircle piece = new BlueCircle(row,col, 'B', getCurrentPlayer().getPlayerID() );
        }

    }
    public long forfeit(){
        //whatever the lose outcome int is
        getCurrentPlayer().setGameOutcome( 0 );
        // other players id
        return 0;
    }

    //ConnectFourModel model = new ConnectFourModel(7,6, Piece.class );
    //Take input, add piece and call check functions, return board//print string??

}
