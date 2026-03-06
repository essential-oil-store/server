package service.admin.user.delete;

public class AdminDeleteUsersResult {
    private final int requestedCount;
    private final int deletedCount;

    public AdminDeleteUsersResult(int requestedCount, int deletedCount) {
        this.requestedCount = requestedCount;
        this.deletedCount = deletedCount;
    }

    public int getRequestedCount() {
        return requestedCount;
    }

    public int getDeletedCount() {
        return deletedCount;
    }
}
