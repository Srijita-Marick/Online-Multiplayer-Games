package networking.responseMessages;

import java.io.Serializable;

public record BooleanResponse(boolean bool) implements Serializable {
}
