package networking;

import match_making.Game;
import match_making.Match;
import match_making.Player;

public class DatabaseManager extends AbstractNetworkManager{
    // This is DatabaseManager Class

    public DatabaseManager() { // Constructor
        super();
    }
    public Player[] getPlayersInQueue(){
        // READ FROM DATABASE FOR ALL PLAYER IDs CURRENTLY QUEUED
        return null;
    }

    public int getPlayerELO(int playerID){
        // READ FROM DATABASE MATCHING PLAYER ID WITH AN ELO
        int elo = 0;
        return elo;
    }

    public void updatePlayerElo(int playerID, int elo){
        // WRITE TO DATABASE
    }

    public int getPlayerID(String playerUsername){
        return 123456789;
    }
}
