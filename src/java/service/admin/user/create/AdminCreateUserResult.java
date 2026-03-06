package service.admin.user.create;

import model.User;

public class AdminCreateUserResult {
    private final User user;

    public AdminCreateUserResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
