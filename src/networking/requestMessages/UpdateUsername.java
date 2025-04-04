package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for updating the username
 *
 * @param userId User ID
 * @param newUserName New Username
 */
public record UpdateUsername(String userId, String newUserName) implements Serializable {
}
