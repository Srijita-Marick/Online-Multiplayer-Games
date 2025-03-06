import game.connect_four.ConnectFour;
import game.tic_tac_toe.TicTacToe;

public class Main {
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        ConnectFour gameC = new ConnectFour();
        game.run();
        gameC.run();
    }
}