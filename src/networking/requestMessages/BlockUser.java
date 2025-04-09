package networking.requestMessages;

import java.io.Serializable;

public record BlockUser(String useToBlock) implements Serializable {
}
