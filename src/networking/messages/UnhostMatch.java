package networking.messages;

import java.io.Serializable;

/**
 * A record object for requests to "unhost" a match.
 * @param playerID the ID of the player who is in said match
 */
public record UnhostMatch(Integer playerID) implements Serializable {
}
