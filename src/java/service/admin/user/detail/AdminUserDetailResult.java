package service.admin.user.detail;

import model.User;

public class AdminUserDetailResult {
    private final User user;

    public AdminUserDetailResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
