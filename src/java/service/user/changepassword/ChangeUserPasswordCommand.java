package service.user.changepassword;

import exception.ValidationException;
import model.User;

public class ChangeUserPasswordCommand {
    private final User currentUser;
    private final String currentPassword;
    private final String newPassword;

    public ChangeUserPasswordCommand(User currentUser, String currentPassword, String newPassword) {
        if (currentUser == null) {
            throw new exception.AuthenticationException("Authentication required");
        }
        if (currentPassword == null || currentPassword.trim().isEmpty()) {
            throw new ValidationException("Current password is required");
        }
        if (newPassword == null || newPassword.trim().isEmpty()) {
            throw new ValidationException("New password is required");
        }
        if (newPassword.equals(currentPassword)) {
            throw new ValidationException("New password must be different from current password");
        }
        if (newPassword.length() < 6) {
            throw new ValidationException("New password must be at least 6 characters");
        }

        this.currentUser = currentUser;
        this.currentPassword = currentPassword;
        this.newPassword = newPassword;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public String getCurrentPassword() {
        return currentPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }
}
