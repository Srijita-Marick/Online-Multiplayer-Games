package database;

import match_making.Game;
import match_making.Match;
import match_making.Player;

import java.util.Queue;
import java.util.Random;

public class MatchmakerQuery {
    Match[] matches;
    Player[] playerInQueue;
    Queue matchQueue;
    public Match[] GetMatchQuery(){
        return this.matches;
    }

    public void UpdateMatchQueue(Queue matchQueue){

    }

    public Player[] getPlayerList(int minELO, int maxELO, Game game, String status){
        return playerInQueue;
    }

    public Match getMatch(String MatchID){
        Match match = new Match();
        return match;
    }

    public String createMatch(Player player1,Player player2,Game game){
        String MatchID = createMatchID();

        return MatchID;
    }

    /**
     * Create a random 13 digit match ID
     * @return MatchID
     *      The match id of the match
     */
    public String createMatchID(){
        String MatchID;
        String randomDigit = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder MatchIDBuilder = new StringBuilder(13);

        //Generate a 13 digit ID
        for(int i=0;i<13;i++){
            int index = random.nextInt(randomDigit.length());
            MatchIDBuilder.append(randomDigit.charAt(index));
        }
        MatchID = MatchIDBuilder.toString();
        return MatchID;
    }

    /**
     * A query that returns the player data from the database
     *
     * @param PlayerID
     *      String of player ID
     *
     * @return player
     */

    public Player getPlayer(String PlayerID){
        Player player = new Player();
        //Database query to return matching player with player's ID

        return  player;
    }

}
