package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for a user request to delete the profile
 *
 * @param userId User ID
 * @param currentPassword current Password
 */
public record DeleteProfile(String userId, String currentPassword) implements Serializable {
}
