package service.admin.order.list;

import java.math.BigDecimal;
import java.time.Instant;

import exception.ValidationException;
import model.Order;

public class AdminOrderListCommand {
    private final Integer userId;
    private final String status;
    private final Instant createdFrom;
    private final Instant createdTo;
    private final BigDecimal minTotal;
    private final BigDecimal maxTotal;
    private final String keyword;
    private final String orderBy;
    private final String sortDirection;
    private final int limit;
    private final int offset;

    public AdminOrderListCommand(
        Integer userId,
        String status,
        String createdFrom,
        String createdTo,
        BigDecimal minTotal,
        BigDecimal maxTotal,
        String keyword,
        String orderBy,
        String sortDirection,
        Integer page,
        Integer limit
    ) {
        if (userId != null && userId <= 0) {
            throw new ValidationException("userId must be greater than 0");
        }
        this.userId = userId;

        String normalizedStatus = normalizeStatus(status);
        validateStatus(normalizedStatus);
        this.status = normalizedStatus;

        this.createdFrom = parseInstant(createdFrom, "createdFrom");
        this.createdTo = parseInstant(createdTo, "createdTo");
        if (this.createdFrom != null && this.createdTo != null && this.createdTo.isBefore(this.createdFrom)) {
            throw new ValidationException("createdTo must be greater than or equal to createdFrom");
        }

        if (minTotal != null && minTotal.signum() < 0) {
            throw new ValidationException("minTotal must be greater than or equal to 0");
        }
        if (maxTotal != null && maxTotal.signum() < 0) {
            throw new ValidationException("maxTotal must be greater than or equal to 0");
        }
        if (minTotal != null && maxTotal != null && maxTotal.compareTo(minTotal) < 0) {
            throw new ValidationException("maxTotal must be greater than or equal to minTotal");
        }
        this.minTotal = minTotal;
        this.maxTotal = maxTotal;

        this.keyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();
        this.orderBy = (orderBy == null || orderBy.trim().isEmpty()) ? "created_at" : orderBy.trim().toLowerCase();
        this.sortDirection = (sortDirection != null && sortDirection.trim().equalsIgnoreCase("ASC")) ? "ASC" : "DESC";

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);
        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getStatus() {
        return status;
    }

    public Instant getCreatedFrom() {
        return createdFrom;
    }

    public Instant getCreatedTo() {
        return createdTo;
    }

    public BigDecimal getMinTotal() {
        return minTotal;
    }

    public BigDecimal getMaxTotal() {
        return maxTotal;
    }

    public String getKeyword() {
        return keyword;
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

    private String normalizeStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return null;
        }
        return status.trim().toLowerCase();
    }

    private void validateStatus(String status) {
        if (status == null) {
            return;
        }
        if (!Order.STATUS_PENDING.equals(status)
            && !Order.STATUS_SHIPPING.equals(status)
            && !Order.STATUS_COMPLETED.equals(status)
            && !Order.STATUS_CANCELLED.equals(status)) {
            throw new ValidationException("Invalid status. Must be pending, shipping, completed, or cancelled");
        }
    }

    private Instant parseInstant(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Instant.parse(value.trim());
        } catch (Exception e) {
            throw new ValidationException(fieldName + " must be ISO-8601 datetime");
        }
    }
}
