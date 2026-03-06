package service.admin.user.create;

import exception.ValidationException;
import model.User;

public class AdminCreateUserCommand {
    private final String email;
    private final String password;
    private final String fullName;
    private final String avatar;
    private final String role;
    private final String status;

    public AdminCreateUserCommand(
        String email,
        String password,
        String fullName,
        String avatar,
        String role,
        String status
    ) {
        if (email == null || email.trim().isEmpty()) {
            throw new ValidationException("email is required");
        }
        this.email = email.trim().toLowerCase();

        if (password == null || password.trim().isEmpty()) {
            throw new ValidationException("password is required");
        }
        if (password.length() < 6) {
            throw new ValidationException("password must be at least 6 characters");
        }
        this.password = password;

        if (fullName == null || fullName.trim().isEmpty()) {
            throw new ValidationException("fullName is required");
        }
        this.fullName = fullName.trim();

        this.avatar = (avatar == null) ? "" : avatar.trim();

        String normalizedRole = (role == null || role.trim().isEmpty()) ? User.ROLE_USER : role.trim().toLowerCase();
        if (!User.ROLE_USER.equals(normalizedRole)
            && !User.ROLE_ADMIN.equals(normalizedRole)
            && !User.ROLE_DELIVERY.equals(normalizedRole)) {
            throw new ValidationException("Invalid role. Must be user, admin, or delivery");
        }
        this.role = normalizedRole;

        String normalizedStatus = (status == null || status.trim().isEmpty()) ? User.STATUS_ACTIVE : status.trim().toLowerCase();
        if (!User.STATUS_ACTIVE.equals(normalizedStatus) && !User.STATUS_INACTIVE.equals(normalizedStatus)) {
            throw new ValidationException("Invalid status. Must be active or inactive");
        }
        this.status = normalizedStatus;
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
}
