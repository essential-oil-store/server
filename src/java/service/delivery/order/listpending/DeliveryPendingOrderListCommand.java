package service.delivery.order.listpending;

import exception.ValidationException;

public class DeliveryPendingOrderListCommand {
    private final String orderBy;
    private final String sortDirection;
    private final int limit;
    private final int offset;

    public DeliveryPendingOrderListCommand(String orderBy, String sortDirection, Integer page, Integer limit) {
        this.orderBy = (orderBy == null || orderBy.trim().isEmpty()) ? "created_at" : orderBy.trim().toLowerCase();
        this.sortDirection = (sortDirection != null && sortDirection.trim().equalsIgnoreCase("ASC")) ? "ASC" : "DESC";

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);

        if (normalizedLimit > 100) {
            throw new ValidationException("limit cannot be greater than 100");
        }

        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }
}
