package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for updating an avatar
 *
 * @param userId User ID
 * @param newAvatar New Avatar
 */
public record UpdateAvatar(String userId, String newAvatar) implements Serializable {
}
