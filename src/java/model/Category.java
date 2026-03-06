package model;

import java.time.Instant;

public class Category {
    private int id;
    private String name;
    private String description;
    private String image;
    private Category parent; // null for root categories
    private String status;
    private Instant createdAt;
    private Instant updatedAt;

    // statuses
    public static final String STATUS_ACTIVE = "active";
    public static final String STATUS_INACTIVE = "inactive";

    public Category() {
        this.id = 0;
        this.name = "";
        this.description = "";
        this.image = "";
        this.parent = null;
        this.status = "";
    }

    public Category(
        int id,
        String name,
        String description,
        String image,
        Category parent,
        String status,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.image = image;
        this.parent = parent;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public Category getParent() {
        return parent;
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

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setParent(Category parent) {
        this.parent = parent;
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

    public boolean isRoot() {
        return parent == null;
    }
}
