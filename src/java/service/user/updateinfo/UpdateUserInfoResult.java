package service.user.updateinfo;

import model.User;

public class UpdateUserInfoResult {
    private final User user;

    public UpdateUserInfoResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
