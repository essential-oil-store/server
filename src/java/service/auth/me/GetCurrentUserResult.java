package service.auth.me;

import model.User;

public class GetCurrentUserResult {
    private final User user;

    public GetCurrentUserResult(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }
}
