package networking.requestMessages;

import profile.Notification;

import java.io.Serializable;

public record DenyFriendRequest(Notification notification) implements Serializable {
}
