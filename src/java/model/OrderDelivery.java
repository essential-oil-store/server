package model;

import java.time.Instant;

public class OrderDelivery {
    private int id;
    private Integer orderId;
    private User deliveryUser;
    private String status;
    private String note;
    private Instant assignedAt;
    private Instant releasedAt;
    private Instant createdAt;
    private Instant updatedAt;

    public static final String STATUS_SHIPPING = "shipping";
    public static final String STATUS_COMPLETED = "completed";
    public static final String STATUS_CANCELLED = "cancelled";

    public OrderDelivery() {
        this.id = 0;
        this.orderId = null;
        this.deliveryUser = null;
        this.status = "";
        this.note = "";
    }

    public OrderDelivery(
        int id,
        Integer orderId,
        User deliveryUser,
        String status,
        String note,
        Instant assignedAt,
        Instant releasedAt,
        Instant createdAt,
        Instant updatedAt
    ) {
        this.id = id;
        this.orderId = orderId;
        this.deliveryUser = deliveryUser;
        this.status = status;
        this.note = note;
        this.assignedAt = assignedAt;
        this.releasedAt = releasedAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public int getId() {
        return id;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public User getDeliveryUser() {
        return deliveryUser;
    }

    public String getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    public Instant getAssignedAt() {
        return assignedAt;
    }

    public Instant getReleasedAt() {
        return releasedAt;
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

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setDeliveryUser(User deliveryUser) {
        this.deliveryUser = deliveryUser;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setAssignedAt(Instant assignedAt) {
        this.assignedAt = assignedAt;
    }

    public void setReleasedAt(Instant releasedAt) {
        this.releasedAt = releasedAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
