package service.admin.product.list;

import java.math.BigDecimal;
import java.time.Instant;

import exception.ValidationException;
import model.Product;

public class AdminProductListCommand {
    private final Integer categoryId;
    private final String status;
    private final Instant createdFrom;
    private final Instant createdTo;
    private final BigDecimal minPrice;
    private final BigDecimal maxPrice;
    private final String keyword;
    private final String orderBy;
    private final String sortDirection;
    private final int limit;
    private final int offset;

    public AdminProductListCommand(
        Integer categoryId,
        String status,
        String createdFrom,
        String createdTo,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String keyword,
        String orderBy,
        String sortDirection,
        Integer page,
        Integer limit
    ) {
        if (categoryId != null && categoryId <= 0) {
            throw new ValidationException("categoryId must be greater than 0");
        }
        this.categoryId = categoryId;

        String normalizedStatus = normalize(status);
        validateStatus(normalizedStatus);
        this.status = normalizedStatus;

        this.createdFrom = parseInstant(createdFrom, "createdFrom");
        this.createdTo = parseInstant(createdTo, "createdTo");
        if (this.createdFrom != null && this.createdTo != null && this.createdTo.isBefore(this.createdFrom)) {
            throw new ValidationException("createdTo must be greater than or equal to createdFrom");
        }

        if (minPrice != null && minPrice.signum() < 0) {
            throw new ValidationException("minPrice must be greater than or equal to 0");
        }
        if (maxPrice != null && maxPrice.signum() < 0) {
            throw new ValidationException("maxPrice must be greater than or equal to 0");
        }
        if (minPrice != null && maxPrice != null && maxPrice.compareTo(minPrice) < 0) {
            throw new ValidationException("maxPrice must be greater than or equal to minPrice");
        }
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;

        this.keyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();
        this.orderBy = (orderBy == null || orderBy.trim().isEmpty()) ? "created_at" : orderBy.trim().toLowerCase();
        this.sortDirection = (sortDirection != null && sortDirection.trim().equalsIgnoreCase("DESC")) ? "DESC" : "ASC";

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);
        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public Instant getCreatedFrom() {
        return createdFrom;
    }

    public Instant getCreatedTo() {
        return createdTo;
    }

    public BigDecimal getMaxPrice() {
        return maxPrice;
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

    private String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim().toLowerCase();
    }

    private void validateStatus(String status) {
        if (status == null) {
            return;
        }
        if (!Product.STATUS_ACTIVE.equals(status)
            && !Product.STATUS_INACTIVE.equals(status)
            && !Product.STATUS_OUT_OF_STOCK.equals(status)) {
            throw new ValidationException("Invalid status. Must be active, inactive, or out_of_stock");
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
