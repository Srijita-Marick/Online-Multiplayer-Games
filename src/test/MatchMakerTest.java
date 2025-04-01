package test;

import match_making.Game;
import match_making.Match;
import match_making.MatchMaker;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class MatchMakerTest {
    private static MatchMaker CHESSMATCHMAKING;
    private static MatchMaker TICTACTOEMATCHMAKING;
    private static MatchMaker CONNECTFOURMATCHMAKING;

    @BeforeAll
    public static void setup(){
        CHESSMATCHMAKING = new MatchMaker(Game.Chess);
        TICTACTOEMATCHMAKING = new MatchMaker(Game.TicTacToe);
        CONNECTFOURMATCHMAKING = new MatchMaker(Game.ConnectFour);
    }

    @Test
    public void findMatchTest(){

    }

    @Test
    public void getOpponentTest{

    }
}
