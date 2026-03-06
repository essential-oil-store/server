package service.admin.category.delete;

public class AdminDeleteCategoriesResult {
    private final int requestedCount;
    private final int deletedCount;

    public AdminDeleteCategoriesResult(int requestedCount, int deletedCount) {
        this.requestedCount = requestedCount;
        this.deletedCount = deletedCount;
    }

    public int getRequestedCount() { return requestedCount; }
    public int getDeletedCount() { return deletedCount; }
}
