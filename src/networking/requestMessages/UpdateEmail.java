package networking.requestMessages;

import java.io.Serializable;

public record UpdateEmail(String userId, String newEmail, String verificationCodeProvided) implements Serializable {
}
