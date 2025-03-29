package match_making;

import database.MatchmakerQuery;
import networking.DatabaseManager;
import game.GameServerController;
import game.chess.ChessServerController;
import game.connect_four.ConnectFourServerController;
import game.tic_tac_toe.TicTacToeServerController;

import java.util.Arrays;
import java.util.Comparator;

import static networking.DatabaseManager.getPlayersInQueue;

public class MatchMaker {
    protected Game game;
    //TODO: Game ENUM needs to move to game package. This is a temporary location

    /**
     * Basic constructor for MatchMaker
     *
     * @param game
     *      The game that they are playing
     */
    MatchMaker(Game game){
        this.game = game;
    }

    /**
     * Adds the
     *
     * @param player1
     *      The player info
     */
    public GameServerController findMatch(Player player1) {
        int ELOdifference = 0;
        int matchingAttempts = 0;
        //TODO: Ideally it would be int matchingAttempts = DatabaseManager.getMatchingAttempts(player1.ID);

        boolean playerFound = false;

        int minELO = Math.max(player1.getELO() - ELOdifference, 0);
        int maxELO = player1.getELO() + ELOdifference;

        Player[] playersList = getPlayersInQueue();

        if (playersList == null)
            return null;

        Arrays.sort(playersList, Comparator.comparingInt(Player::getELO));

        System.out.println("Finding Match");
        if (matchingAttempts <= 5) {
            ELOdifference = 50;
        }
        else if (matchingAttempts <= 10) {
            ELOdifference = 100;
        }
        else {
            ELOdifference = 10000;
        }

        GameServerController controller = null;
        if (playersList[0].getID() != player1.getID()
                && Math.abs(playersList[0].getELO() - player1.getELO()) <= ELOdifference) {
            switch (game) {
                case Chess -> controller = new ChessServerController();
                case ConnectFour -> controller = new ConnectFourServerController();
                case TicTacToe -> controller = new TicTacToeServerController();
            }
            controller.addPlayer(player1.getID());
            controller.addPlayer(playersList[0].getID());
        }
        else if (playersList[1].getID() != player1.getID()
                && Math.abs(playersList[1].getELO() - player1.getELO()) <= ELOdifference) {
            switch (game) {
                case Chess -> controller = new ChessServerController();
                case ConnectFour -> controller = new ConnectFourServerController();
                case TicTacToe -> controller = new TicTacToeServerController();
            }
            controller.addPlayer(player1.getID());
            controller.addPlayer(playersList[1].getID());
        }
        return controller;
    }

    /**
     * Join a match that was already made
     *
     * @param player
     *      The player that join the match
     * @param match
     *      The match that was created
     * @return status
     *      return a boolean statement to networking
     */
    public boolean joinMatch(Player player,Match match){
        //TODO: Check if the match is available
        //Check if match exist in database
        if(MATCHMAKERQUERY.getMatch(match.MATCHID) == null){
            System.out.println("Match does not exist in database");
            //If not create the match in database
            // TODO: Create match
        }
        //TODO: Check if the match has a player

        //TODO: Connect the player to the match via networking

        //TODO: Check if the player has joined the match
        //This is temporary until we can figure out a way to check if we join the match
        boolean MatchJoin = true;
        if (MatchJoin) {
            return true;
        }
        else {
            return false;
        }
    }
}
