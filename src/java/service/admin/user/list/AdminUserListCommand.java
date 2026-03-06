package service.admin.user.list;

import java.time.Instant;

import exception.ValidationException;
import model.User;

public class AdminUserListCommand {
    private final String role;
    private final String status;
    private final Instant createdFrom;
    private final Instant createdTo;
    private final String keyword;
    private final String orderBy;
    private final String sortDirection;
    private final int limit;
    private final int offset;

    public AdminUserListCommand(
        String role,
        String status,
        String createdFrom,
        String createdTo,
        String keyword,
        String orderBy,
        String sortDirection,
        Integer page,
        Integer limit
    ) {
        String normalizedRole = normalize(role);
        validateRole(normalizedRole);
        this.role = normalizedRole;

        String normalizedStatus = normalize(status);
        validateStatus(normalizedStatus);
        this.status = normalizedStatus;

        this.createdFrom = parseInstant(createdFrom, "createdFrom");
        this.createdTo = parseInstant(createdTo, "createdTo");
        if (this.createdFrom != null && this.createdTo != null && this.createdTo.isBefore(this.createdFrom)) {
            throw new ValidationException("createdTo must be greater than or equal to createdFrom");
        }

        this.keyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();
        this.orderBy = (orderBy == null || orderBy.trim().isEmpty()) ? "created_at" : orderBy.trim().toLowerCase();
        this.sortDirection = (sortDirection != null && sortDirection.trim().equalsIgnoreCase("ASC")) ? "ASC" : "DESC";

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);
        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    public String getRole() {
        return role;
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

    private String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim().toLowerCase();
    }

    private void validateRole(String role) {
        if (role == null) {
            return;
        }
        if (!User.ROLE_USER.equals(role)
            && !User.ROLE_ADMIN.equals(role)
            && !User.ROLE_DELIVERY.equals(role)) {
            throw new ValidationException("Invalid role. Must be user, admin, or delivery");
        }
    }

    private void validateStatus(String status) {
        if (status == null) {
            return;
        }
        if (!User.STATUS_ACTIVE.equals(status) && !User.STATUS_INACTIVE.equals(status)) {
            throw new ValidationException("Invalid status. Must be active or inactive");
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
