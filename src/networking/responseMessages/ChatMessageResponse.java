package networking.responseMessages;

import java.io.Serializable;

/**
 * A record object for a chat message response from the server
 *
 * @param message chat message content
 */
public record ChatMessageResponse(String message) implements Serializable {
}
