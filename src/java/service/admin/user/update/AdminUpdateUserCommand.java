package service.admin.user.update;

import exception.ValidationException;
import model.User;

public class AdminUpdateUserCommand {
    private final int userId;
    private final String email;
    private final String password;
    private final String fullName;
    private final String avatar;
    private final String role;
    private final String status;

    public AdminUpdateUserCommand(
        Integer userId,
        String email,
        String password,
        String fullName,
        String avatar,
        String role,
        String status
    ) {
        if (userId == null || userId <= 0) {
            throw new ValidationException("userId is required and must be greater than 0");
        }
        this.userId = userId;

        this.email = normalizeEmail(email);

        if (password != null && !password.trim().isEmpty() && password.length() < 6) {
            throw new ValidationException("password must be at least 6 characters");
        }
        this.password = (password == null || password.trim().isEmpty()) ? null : password;

        this.fullName = normalizeString(fullName);
        this.avatar = normalizeString(avatar);

        String normalizedRole = normalizeString(role);
        if (normalizedRole != null) {
            normalizedRole = normalizedRole.toLowerCase();
            if (!User.ROLE_USER.equals(normalizedRole)
                && !User.ROLE_ADMIN.equals(normalizedRole)
                && !User.ROLE_DELIVERY.equals(normalizedRole)) {
                throw new ValidationException("Invalid role. Must be user, admin, or delivery");
            }
        }
        this.role = normalizedRole;

        String normalizedStatus = normalizeString(status);
        if (normalizedStatus != null) {
            normalizedStatus = normalizedStatus.toLowerCase();
            if (!User.STATUS_ACTIVE.equals(normalizedStatus) && !User.STATUS_INACTIVE.equals(normalizedStatus)) {
                throw new ValidationException("Invalid status. Must be active or inactive");
            }
        }
        this.status = normalizedStatus;

        if (this.email == null
            && this.password == null
            && this.fullName == null
            && this.avatar == null
            && this.role == null
            && this.status == null) {
            throw new ValidationException("At least one field must be provided to update");
        }
    }

    public int getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public String getAvatar() {
        return avatar;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    private String normalizeEmail(String value) {
        String normalized = normalizeString(value);
        return normalized == null ? null : normalized.toLowerCase();
    }

    private String normalizeString(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }
}
