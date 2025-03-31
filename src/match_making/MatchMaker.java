package match_making;

import database.MatchmakerQuery;
import game.GameServerController;
import game.chess.ChessServerController;
import game.connect_four.ConnectFourServerController;
import game.tic_tac_toe.TicTacToeServerController;

import java.util.Queue;
import java.util.Random;

public class    MatchMaker {
    protected String MATCHID = "DEFAULT";
    protected Game GAME;
    //Game ENUM needs to move to game package. This is a temporary location
    MatchmakerQuery matchmakerQuery;

    /**
     * Adding the player into the queue appropriate to their ELO and updating it to the database
     *
     * @param player
     *      The player info
     * @param game
     *      The game type
     */
    public void findMatch(Player player, Game game) throws InterruptedException {
        int ELOdifference = 0;
        String status = "Looking";
        boolean playerFound = false;
        int MatchMakingAttempts = 0;
        while(!playerFound){
            int minELO = player.ELO - ELOdifference;
            int maxELO = player.ELO + ELOdifference;
            if(minELO < 0){
                minELO = 0;
            }
            Player[] playersList = matchmakerQuery.getPlayer(minELO,maxELO,game,status);
            if(playersList == null){
                MatchMakingAttempts += 1;
                if (ELOdifference<=300){
                    ELOdifference += 100;
                }else if(ELOdifference <= 1000){
                    ELOdifference += 50;
                }else{
                    ELOdifference = 10000000;
                }
                Thread.sleep(5000);
            }else{
                
            }
        }

    }

    /**
     * Auto creating the match from the queue from the database for every elo and game
     */
    public void AutoCreateMatch(){
        //Initializing Rank and Game variable
        Rank BronzeRank = Rank.BRONZE;
        Rank SilverRank = Rank.SILVER;
        Rank GoldRank = Rank.GOLD;
        Rank PlatinumRank = Rank.PLATINUM;
        Rank EmeraldRank = Rank.EMERALD;
        Rank DiamondRank = Rank.DIAMOND;

        Game ChessGame = Game.Chess;
        Game TicTacToeGame = Game.TicTacToe;
        Game ConnectFourGame = Game.ConnectFour;

        //Chess Bronze Rank thread
        Runnable BronzeChessMatchTask = new Runnable() {
            @Override
            public void run() {
                createMatchFromQueue(BronzeRank,ChessGame);
            }
        };
        Thread BronzeChess = new Thread(BronzeChessMatchTask);
        BronzeChess.start();

        //Chess Silver Rank Thread
        Runnable SilverChessMatchTask = new Runnable() {
            @Override
            public void run() {
                createMatchFromQueue(SilverRank,ChessGame);
            }
        };
        Thread SilverChess = new Thread(SilverChessMatchTask);
        SilverChess.start();

        //Chess Gold Rank Thread
        Runnable GoldChessMatchTask = new Runnable() {
            @Override
            public void run() {
                createMatchFromQueue(GoldRank,ChessGame);
            }
        };
        Thread GoldChess = new Thread(GoldChessMatchTask);
        GoldChess.start();

    }

    /**
     *
     * @param rank
     *      Rank of the player in the queue
     * @param game
     *      Game being play
     * @return GameController
     *      return game controller for the game to network
     */
    //Currently awaiting game logic to finish GameController
    public void createMatchFromQueue(Rank rank, Game game){
        int minimumELO = rank.getMinimumELO();
        int maximumELO = rank.getMaximumELO();
        Queue gameQueue = matchmakerQuery.GetMatchQueue(minimumELO,maximumELO,game);
        Player player1 = (Player) gameQueue.remove();
        Player player2 = (Player) gameQueue.remove();

    }

    /**
     * Creating match for players in the same party
     *
     * @param player1
     *      Player 1 info
     * @param player2
     *      Player 2 info
     * @param game
     *      The game being played
     * @return GameController
     *      Return game controller for the game to network
     */
    public GameServerController createMatch(Player player1, Player player2, Game game) {
        GameServerController gsc;
        switch (game) {
            case Chess:
                gsc = new ChessServerController();
                break;
            case ConnectFour:
                gsc = new ConnectFourServerController();
                break;
            case TicTacToe:
                gsc = new TicTacToeServerController();
                break;
            default:
                gsc = null;
                break;
        }
        return gsc;
    }

    /**
     * Join a match that was already made
     *
     * @param player
     * @param match
     * @return status
     *      return a boolean statement to networking
     */
    public boolean joinMatch(Player player,Match match){
        //TODO: Check if the match is available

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
}
