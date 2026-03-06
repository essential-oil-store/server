package service.admin.user.list;

import java.util.List;

import model.User;

public class AdminUserListResult {
    private final List<User> users;
    private final int total;
    private final int limit;
    private final int offset;

    public AdminUserListResult(List<User> users, int total, int limit, int offset) {
        this.users = users;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    public List<User> getUsers() {
        return users;
    }

    public int getTotal() {
        return total;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }
}
