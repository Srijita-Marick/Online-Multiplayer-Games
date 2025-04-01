package networking;

import game.chess.ChessServerController;
import game.connect_four.ConnectFourServerController;
import game.tic_tac_toe.TicTacToeServerController;
import match_making.*;
import java.util.*;
import networking.*;
import static match_making.Game.*;

public class ServerStub {
    // THIS FILE IS TEMPORARY FOR TESTING
    // WILL NOT BE USED FOR FURTHER IMPLEMENTATION
    // THIS IS JUST A STUB. NO SOCKET AND SYNCHRONIZATION INCLUDED
    // BUT THESE METHODS WILL BE A GOOD START FOR ACTUAL SERVER IMPLEMENTATION

    public ServerStub() {
        MatchDatabaseManager matchDB = new MatchDatabaseManager();
        QueueDatabaseManager queueDB = new QueueDatabaseManager();
        ProfileDatabaseManager profileDB = new ProfileDatabaseManager();
        // MatchMaker ticTacToeMatchMaker = new MatchMaker(TicTacToe, matchDB, queueDB, profileDB);
        // MatchMaker chessMatchMaker = new MatchMaker(Chess, matchDB, queueDB, profileDB);
        // MatchMaker connect4MatchMaker = new MatchMaker(ConnectFour, matchDB, queueDB, profileDB);
        TicTacToeServerController ticTacToeServerController = new TicTacToeServerController();
        ChessServerController chessServerController = new ChessServerController();
        ConnectFourServerController connectFourServerController = new ConnectFourServerController();
    }

    public boolean userLogin(String username, String password) {
        // boolean result = UserAuthentication.login(username, password);
        return true;
    }

    public boolean userRegister(String email, String password, String user, String confirmPass) {
        // boolean result = UserAuthentication.signup(email, password, user, confirmPass);
        return true;
    }

    public boolean updateProfile(String user, String newBio) {
        // boolean result = ProfileSettings.editBio(user, newBio);
        return true;
    }

    /*public ArrayList<GameStatistics> retrieveLeaderboardByWin(int accountID, Game game, DatabaseManager db, boolean greatestToLeast){
        LeaderBoard leaderBoard = new LeaderBoard(accountID, game, db);
        ArrayList<GameStatistics> board = leaderBoard.getSortedByWins(greatestToLeast);
        return board;
    }*/

   /*public ArrayList<GameStatistics> retrieveLeaderboardByFriends(int accountID, Game game, DatabaseManager db){
        LeaderBoard leaderBoard = new LeaderBoard(accountID, game, db);
        ArrayList<GameStatistics> board = leaderBoard.getFilteredByFriends();
        return board;
    }*/

    /*public GameServerController findGame(int playerID, String gameName) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.findMatch(playerID);
            case "chess" -> chessMatchMaker.findMatch(playerID);
            case "connect4" -> connect4MatchMaker.findMatch(playerID);
            default -> null;
        };
    }*/

    /*public void hostMatch(String gameName,int playerID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.hostMatch(playerID);
            case "chess" -> chessMatchMaker.hostMatch(playerID);
            case "connect4" -> connect4MatchMaker.hostMatch(playerID);
            default -> null;
        };
    }*/

    /*public void unhostMatch(String gameName,int playerID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.unhostMatch(playerID);
            case "chess" -> chessMatchMaker.unhostMatch(playerID);
            case "connect4" -> connect4MatchMaker.unhostMatch(playerID);
            default -> null;
        };
    }*/

    /*public GameServerController joinMatch(String gameName,int playerID, int hostID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.joinMatch(playerID, hostID);
            case "chess" -> chessMatchMaker.joinMatch(playerID, hostID);
            case "connect4" -> connect4MatchMaker.joinMatch(playerID, hostID);
            default -> null;
        };
    }*/

    /*public void registerChallenge(String gameName, int challengerID, int challengedID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.registerChallenge(challengerID, challengedID);
            case "chess" -> chessMatchMaker.registerChallenge(challengerID, challengedID);
            case "connect4" -> connect4MatchMaker.registerChallenge(challengerID, challengedID);
            default -> null;
        };
    }*/

    /*public void deregisterChallenge(String gameName, int challengerID, int challengedID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.deregisterChallenge(challengerID, challengedID);
            case "chess" -> chessMatchMaker.deregisterChallenge(challengerID, challengedID);
            case "connect4" -> connect4MatchMaker.deregisterChallenge(challengerID, challengedID);
            default -> null;
        };
    }*/

    /*public GameServerController acceptChallenge(String gameName, int challengerID, int challengedID) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeMatchMaker.acceptChallenge(challengerID, challengedID);
            case "chess" -> chessMatchMaker.acceptChallenge(challengerID, challengedID);
            case "connect4" -> connect4MatchMaker.acceptChallenge(challengerID, challengedID);
            default -> null;
        };
    }*/

    /*public Map<String, Object> movePiece(String gameName, int x, int y) {
        return switch (gameName) {
            case "tic-tac-toe" -> ticTacToeServerController.placePiece(x, y);
            case "chess" -> chessMatchMaker.placePiece(x, y);
            case "connect4" -> connect4MatchMaker.placePiece(x, y);
            default -> null;
        };
    }*/

    /*public void ticTacToeAddPlayer(long playerID) {
        ticTacToeServerController.addPlayer(playerID);
    }*/

    /*public void ticTacToeRemovePlayer(long playerID) {
        ticTacToeServerController.removePlayer(playerID);
    }*/
}