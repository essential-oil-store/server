package service.user.changepassword;

import model.User;

public class ChangeUserPasswordResult {
    private final User user;

    public ChangeUserPasswordResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
