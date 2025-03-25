package match_making;

import database.MatchmakerQuery;

public class MatchMaker {
    protected Game GAME;
    //Game ENUM needs to move to game package. This is a temporary location

    MatchmakerQuery MATCHMAKERQUERY;

    Player PLAYER1;
    Player PLAYER2;

    /**
     * Basic constructor for MatchMaker
     *
     * @param player1
     *      The player 1 info
     * @param player2
     *      The player 2 info
     * @param game
     *      The game that they are playing
     */
    MatchMaker(Player player1,Player player2,Game game){
        MatchmakerQuery matchmakerQuery = new MatchmakerQuery();
        this.PLAYER1 = player1;
        this.PLAYER2 = player2;
        this.GAME = game;

        //Check if player is solo queueing
        if(this.PLAYER2 == null){
            findMatch(this.PLAYER1,this.GAME);
        }else{
            //Create match for two players
            String MatchID = matchmakerQuery.createMatch(this.PLAYER1,this.PLAYER2,this.GAME);
            Match match = matchmakerQuery.getMatch(MatchID);

            //Join the match for those players
            joinMatch(PLAYER1,match);
            joinMatch(PLAYER2,match);
        }
    }

    /**
     * Adding the player into the queue appropriate to their ELO and updating it to the database
     *
     * @param player1
     *      The player info
     * @param game
     *      The game type
     */
    public void findMatch(Player player1, Game game) {

        this.PLAYER1 = player1;
        this.GAME = game;

        int ELOdifference = 0;

        String status = "Looking";

        boolean playerFound = false;

        while(!playerFound){
            int minELO = player1.ELO - ELOdifference;
            int maxELO = player1.ELO + ELOdifference;

            if(minELO < 0){
                minELO = 0;
            }

            Player[] playersList = MATCHMAKERQUERY.getPlayerList(minELO,maxELO,game,status);

            if(playersList == null){
                if (ELOdifference<=300){
                    ELOdifference += 100;
                }else if(ELOdifference <= 1000){
                    ELOdifference += 50;
                }else{
                    ELOdifference = 10000000;
                }
                System.out.println("Finding Match");
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }else{
                this.PLAYER2 = playersList[0];
                for (int i=0;i<playersList.length;i++){
                    Player currentPlayer = playersList[i];
                    if (Math.abs(currentPlayer.ELO-player1.ELO)<Math.abs(PLAYER2.ELO)-player1.ELO)
                        this.PLAYER2 = currentPlayer;
                }
                playerFound = true;
            }
        }

        MATCHMAKERQUERY.createMatch(this.PLAYER1,this.PLAYER2,game);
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
            System.err.println("Match does not exist in database");
            //If not create the match in database
            MATCHMAKERQUERY.createMatch(this.PLAYER1,this.PLAYER2,this.GAME);
        }
        //TODO: Check if the match has a player

        //TODO: Connect the player to the match via networking

        //TODO: Check if the player has joined the match
        //This is temporary until we can figure out a way to check if we join the match
        boolean MatchJoin = true;
        if(MatchJoin){
            return true;
        }else{
            return false;
        }
    }


}
