package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for sending/receiving chat messages.
 * @param playerID ID of the player from whom the message originated
 * @param message the message
 */
public record ChatMessage(Integer playerID, String message) implements Serializable {
}
