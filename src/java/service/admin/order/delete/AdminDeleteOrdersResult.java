package service.admin.order.delete;

public class AdminDeleteOrdersResult {
    private final int requestedCount;
    private final int deletedCount;

    public AdminDeleteOrdersResult(int requestedCount, int deletedCount) {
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
