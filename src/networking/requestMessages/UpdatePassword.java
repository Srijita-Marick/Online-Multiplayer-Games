package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for updating user password
 */
public record UpdatePassword(String currentPassword, String newPassword, String retypeNewPassword) implements Serializable {
}
