package networking.messages;

import java.io.Serializable;

/**
 *
 * @param playerID
 * @param hostID
 */
public record JoinMatch(Integer playerID, Integer hostID) implements Serializable {
}
