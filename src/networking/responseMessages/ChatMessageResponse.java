package networking.responseMessages;

import java.io.Serializable;

public record ChatMessageResponse(String message) implements Serializable {
}
