package model;

import java.time.Instant;

public class CartItem {
    private int id;
    private User user;
    private Product product;
    private int quantity;
    private Instant createdAt;
    private Instant updatedAt;

    public CartItem() {
        this.id = 0;
        this.user = null;
        this.product = null;
        this.quantity = 0;
    }

    public CartItem(
        int id,
        User user,
        Product product,
        int quantity,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.user = user;
        this.product = product;
        this.quantity = quantity;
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

    public int getQuantity() {
        return quantity;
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

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
