package service.admin.user.detail;

import exception.ValidationException;

public class AdminUserDetailCommand {
    private final int userId;

    public AdminUserDetailCommand(Integer userId) {
        if (userId == null || userId <= 0) {
            throw new ValidationException("id is required and must be greater than 0");
        }
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }
}
