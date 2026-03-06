package service.user.updateavatar;

import exception.ValidationException;
import model.User;

public class UpdateUserAvatarCommand {
    private final User currentUser;
    private final String avatar;

    public UpdateUserAvatarCommand(User currentUser, String avatar) {
        if (currentUser == null) {
            throw new exception.AuthenticationException("Authentication required");
        }
        if (avatar == null || avatar.trim().isEmpty()) {
            throw new ValidationException("Avatar is required");
        }

        this.currentUser = currentUser;
        this.avatar = avatar.trim();
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public String getAvatar() {
        return avatar;
    }
}
