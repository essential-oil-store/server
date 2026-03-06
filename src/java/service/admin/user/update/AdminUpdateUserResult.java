package service.admin.user.update;

import model.User;

public class AdminUpdateUserResult {
    private final User user;

    public AdminUpdateUserResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
