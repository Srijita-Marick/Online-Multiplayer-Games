package profile;

import match_making.Game;

import java.util.ArrayList;

/**
 * This is where the notifications show up under each user's profile
 */
public class NotificationCentre {
    ArrayList<Notification> notifications;

    /**
     * Adds a notification to "notifications" in the form of a friend request
     * @param otherID is the userID of the person who sent the request
     */
    public void addFriendRequestNotif(int otherID){
    }

    /**
     * Adds a notification to "notifications" in the form of a friend request
     * @param otherID is the userID of the person challenging you
     * @param game is the Game you are being challenged to **CONFIRM LATER THAT THIS IS HOW IT WORKS**
     */
    public void addChallengeNotif(int otherID, Game game){

    }

    /**
     * When a request is either accepted or denied, the notification will be removed from the centre
     * @param notification is the notification to be resolved
     */
    public void resolveNotif(String notification){
        notifications.remove(notification);
    }
}