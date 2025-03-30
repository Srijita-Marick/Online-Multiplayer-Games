package match_making;

import static networking.MatchDatabaseManager.getPlayerELO;

public class Player {
    private final int ID;
    private final int CHESS_ELO;
    private final int TICTACTOE_ELO;
    private final int CONNECTFOUR_ELO;

    public int getID() {
        return ID;
    }

    public int getELO(Game game) {
        switch (game){
            case Game.Chess: return this.CHESS_ELO;
            case Game.TicTacToe: return this.TICTACTOE_ELO;
            case Game.ConnectFour: return this.CONNECTFOUR_ELO;
            default: return 0;
        }
    }

    public Player(int ID) {
        this.ID = ID;
        this.CHESS_ELO = getPlayerELO(ID,Game.Chess);
        this.TICTACTOE_ELO = getPlayerELO(ID,Game.TicTacToe);
        this.CONNECTFOUR_ELO = getPlayerELO(ID,Game.ConnectFour);
    }
}
