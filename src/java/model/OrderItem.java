package model;

import java.math.BigDecimal;
import java.time.Instant;

public class OrderItem {
    private int id;
    private Order order;
    private Product product;
    private int quantity;
    private BigDecimal price;
    private Instant createdAt;
    private Instant updatedAt;

    public OrderItem() {
        this.id = 0;
        this.order = null;
        this.product = null;
        this.quantity = 0;
        this.price = BigDecimal.ZERO;
    }

    public OrderItem(
        int id,
        Order order,
        Product product,
        int quantity,
        BigDecimal price,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.price = price;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public Order getOrder() {
        return order;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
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

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
