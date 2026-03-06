package service.admin.category.list;

import java.time.Instant;

import exception.ValidationException;
import model.Category;

public class AdminCategoryListCommand {
    private final Integer parentId;
    private final Boolean root;
    private final String status;
    private final Instant createdFrom;
    private final Instant createdTo;
    private final String keyword;
    private final String orderBy;
    private final String sortDirection;
    private final int limit;
    private final int offset;

    public AdminCategoryListCommand(
            Integer parentId,
            Boolean root,
            String status,
            String createdFrom,
            String createdTo,
            String keyword,
            String orderBy,
            String sortDirection,
            Integer page,
            Integer limit) {
        if (parentId != null && parentId <= 0) {
            throw new ValidationException("parentId must be greater than 0");
        }
        if (Boolean.TRUE.equals(root) && parentId != null) {
            throw new ValidationException("Cannot use root=true together with parentId");
        }
        this.parentId = parentId;
        this.root = root;

        String normalizedStatus = normalize(status);
        if (normalizedStatus != null
                && !Category.STATUS_ACTIVE.equals(normalizedStatus)
                && !Category.STATUS_INACTIVE.equals(normalizedStatus)) {
            throw new ValidationException("Invalid status. Must be active or inactive");
        }
        this.status = normalizedStatus;

        this.createdFrom = parseInstant(createdFrom, "createdFrom");
        this.createdTo = parseInstant(createdTo, "createdTo");
        if (this.createdFrom != null && this.createdTo != null && this.createdTo.isBefore(this.createdFrom)) {
            throw new ValidationException("createdTo must be greater than or equal to createdFrom");
        }

        this.keyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim().toLowerCase();

        String normalizedOrderBy = (orderBy == null || orderBy.trim().isEmpty()) ? "created_at"
                : orderBy.trim().toLowerCase();
        if (!"id".equals(normalizedOrderBy)
                && !"name".equals(normalizedOrderBy)
                && !"status".equals(normalizedOrderBy)
                && !"parent_id".equals(normalizedOrderBy)
                && !"created_at".equals(normalizedOrderBy)
                && !"updated_at".equals(normalizedOrderBy)) {
            throw new ValidationException("Invalid orderBy");
        }
        this.orderBy = normalizedOrderBy;

        this.sortDirection = (sortDirection != null && "ASC".equalsIgnoreCase(sortDirection.trim())) ? "ASC" : "DESC";

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);
        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    private String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim().toLowerCase();
    }

    private Instant parseInstant(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Instant.parse(value.trim());
        } catch (Exception e) {
            throw new ValidationException(field + " must be ISO-8601 datetime");
        }
    }

    public Integer getParentId() {
        return parentId;
    }

    public Boolean getRoot() {
        return root;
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
}
