package profile;

import networking.ProfileDatabaseManager;

public class Notification {
    private int userID;     // the ID of the profile it's associated with
    private int senderID;   // the ID of the person who sent the request
    private NotifType type;    // there are two types of notifications: friend request or a game challenge
    private ProfileDatabaseManager profileDatabaseManager = new ProfileDatabaseManager();


    Notification(int userID, int senderID, NotifType type){
        this.userID = userID;
        this.senderID = senderID;
        this.type = type;
    }

    /**
     * @return the notification as a String
     */

    @Override
    public String toString() {

        // always start message with the sender's username
        String message = profileDatabaseManager.getPlayerUsername(senderID);

        // if it's a friend request, then we just state they want to be your friend
        if(type==NotifType.FRIEND){
            message += " wants to be your friend!";
        }

        // if it's a challenge, then we tell them what game they've been challenged to
        else {
            message += " has challenged you to a game of ";
            if(type==NotifType.CHESS_CHALLANGE){
                message += "chess!";
            } else if (type==NotifType.TICTACTOE_CHALLENGE){
                message += "tic-tac-toe!";
            } else if (type==NotifType.CONNECT4_CHALLENGE){
                message += "connect4!";
            }
        }

        // return the message
        return message;
    }
}

/**
 * These are the types of messages that could be sent
 */
enum NotifType{
    FRIEND,
    CHESS_CHALLANGE,
    TICTACTOE_CHALLENGE,
    CONNECT4_CHALLENGE
}
