package networking.responseMessages;

import java.io.Serializable;

public record ObjectResponse(Object data) implements Serializable {
}
