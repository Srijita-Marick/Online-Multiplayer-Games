package database;

import match_making.Game;
import match_making.Match;
import match_making.Player;
import java.sql.*;

import java.util.Queue;

public class MatchmakerQuery {
    Match[] matches;
    Player[] playerInQueue;
    Queue matchQueue;
    public Match[] GetMatchQuery(){
        return this.matches;
    }
    public Queue GetMatchQueue(int minimumELO, int maximumELO, Game game){
        Queue matchQueue = null;
        return matchQueue;
    }
    public void UpdateMatchQueue(Queue matchQueue){

    }
}
