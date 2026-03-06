package service.user.updateavatar;

import model.User;

public class UpdateUserAvatarResult {
    private final User user;

    public UpdateUserAvatarResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
