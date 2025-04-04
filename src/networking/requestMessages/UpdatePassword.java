package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for updating user password
 *
 * @param currentPassword Current Password
 * @param newPassword New Password
 * @param retypeNewPassword Confirmed New Password
 */
public record UpdatePassword(String currentPassword, String newPassword, String retypeNewPassword) implements Serializable {
}
