package model;

import java.math.BigDecimal;
import java.time.Instant;

public class Order {
    private int id;
    private User user;
    private String status;
    private BigDecimal total;
    private String shippingAddress;
    private String shippingPhone;
    private String shippingName;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;

    // Order statuses
    public static final String STATUS_PENDING = "pending";      // Chờ
    public static final String STATUS_SHIPPING = "shipping";    // Đang vận chuyển
    public static final String STATUS_COMPLETED = "completed";  // Hoàn thành
    public static final String STATUS_CANCELLED = "cancelled";  // Hủy

    public Order() {
        this.id = 0;
        this.user = null;
        this.status = "";
        this.total = BigDecimal.ZERO;
        this.shippingAddress = "";
        this.shippingPhone = "";
        this.shippingName = "";
        this.notes = "";
    }

    public Order(
        int id,
        User user,
        String status,
        BigDecimal total,
        String shippingAddress,
        String shippingPhone,
        String shippingName,
        String notes,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.user = user;
        this.status = status;
        this.total = total;
        this.shippingAddress = shippingAddress;
        this.shippingPhone = shippingPhone;
        this.shippingName = shippingName;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getShippingPhone() {
        return shippingPhone;
    }

    public String getShippingName() {
        return shippingName;
    }

    public String getNotes() {
        return notes;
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

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setShippingPhone(String shippingPhone) {
        this.shippingPhone = shippingPhone;
    }

    public void setShippingName(String shippingName) {
        this.shippingName = shippingName;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
