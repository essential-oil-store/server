package service.admin.product.delete;

public class AdminDeleteProductsResult {
    private final int requestedCount;
    private final int deletedCount;

    public AdminDeleteProductsResult(int requestedCount, int deletedCount) {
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
