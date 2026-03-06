package service.user.updateinfo;

import exception.ValidationException;
import model.User;

public class UpdateUserInfoCommand {
    private final User currentUser;
    private final String fullName;

    public UpdateUserInfoCommand(User currentUser, String fullName) {
        if (currentUser == null) {
            throw new exception.AuthenticationException("Authentication required");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new ValidationException("Full name is required");
        }

        this.currentUser = currentUser;
        this.fullName = fullName.trim();
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public String getFullName() {
        return fullName;
    }
}
