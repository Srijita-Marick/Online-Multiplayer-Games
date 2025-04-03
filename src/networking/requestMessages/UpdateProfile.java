package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for requests to update a user's profile.
 * @param username info
 * @param bio info
 */
public record UpdateProfile(String username, String bio) implements Serializable {
}
