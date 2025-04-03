package networking.requestMessages;

import java.io.Serializable;

public record Register(String email, String password, String user, String confirmPass) implements Serializable {
}
