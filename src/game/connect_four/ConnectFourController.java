package game.connect_four;

import game.GameController;
import game.GameModel;
import game.connect_four.pieces.RedCircle;

public class ConnectFourController extends GameController {
    //This is recommended might change
    public ConnectFourController(GameModel model, int maxPlayers) {
        super( model, maxPlayers );
    }
    ConnectFourModel model = new ConnectFourModel(7,6, RedCircle.class );
    //Take input, add piece and call check functions, return board//print string??
    //
}
