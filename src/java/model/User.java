package model;

import java.time.Instant;

public class User {
    private int id;
    private String email;
    private String hashPassword;
    private String fullName;
    private String avatar;
    private String role;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    // roles
    public static final String ROLE_USER = "user";
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_DELIVERY = "delivery";

    // statuses
    public static final String STATUS_ACTIVE = "active";
    public static final String STATUS_INACTIVE = "inactive";

    public User() {
        this.id = 0;
        this.email = "";
        this.hashPassword = "";
        this.fullName = "";
        this.avatar = "";
        this.role = "";
        this.status = "";
    }

    public User(
        int id,
        String email,
        String hashPassword,
        String fullName,
        String avatar,
        String role,
        String status,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.email = email;
        this.hashPassword = hashPassword;
        this.fullName = fullName;
        this.avatar = avatar;
        this.role = role;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getHashPassword() {
        return hashPassword;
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
    
    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }
        
    public void setHashPassword(String hashPassword) {
        this.hashPassword = hashPassword;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
