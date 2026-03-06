package model;

import java.time.Instant;

public class WishlistItem {
    private int id;
    private User user;
    private Product product;
    private Instant createdAt;
    private Instant updatedAt;

    public WishlistItem() {
        this.id = 0;
        this.user = null;
        this.product = null;
    }

    public WishlistItem(
        int id,
        User user,
        Product product,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.user = user;
        this.product = product;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Product getProduct() {
        return product;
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

    public void setUser(User user) {
        this.user = user;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
