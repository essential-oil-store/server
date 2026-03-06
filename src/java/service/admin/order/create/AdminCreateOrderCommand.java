package service.admin.order.create;

import java.util.ArrayList;
import java.util.List;

import exception.ValidationException;
import model.Order;
import service.admin.order.item.AdminOrderItemInput;

public class AdminCreateOrderCommand {
    private final int userId;
    private final String status;
    private final String shippingAddress;
    private final String shippingPhone;
    private final String shippingName;
    private final String notes;
    private final List<AdminOrderItemInput> items;

    public AdminCreateOrderCommand(
        Integer userId,
        String status,
        String shippingAddress,
        String shippingPhone,
        String shippingName,
        String notes,
        List<AdminOrderItemInput> items
    ) {
        if (userId == null || userId <= 0) {
            throw new ValidationException("userId is required");
        }
        if (shippingAddress == null || shippingAddress.trim().isEmpty()) {
            throw new ValidationException("Shipping address is required");
        }
        if (shippingPhone == null || shippingPhone.trim().isEmpty()) {
            throw new ValidationException("Shipping phone is required");
        }
        if (shippingName == null || shippingName.trim().isEmpty()) {
            throw new ValidationException("Shipping name is required");
        }

        String normalizedStatus = normalizeStatus(status);
        validateStatus(normalizedStatus);

        if (items == null || items.isEmpty()) {
            throw new ValidationException("items is required");
        }

        this.userId = userId;
        this.status = normalizedStatus;
        this.shippingAddress = shippingAddress.trim();
        this.shippingPhone = shippingPhone.trim();
        this.shippingName = shippingName.trim();
        this.notes = notes != null ? notes.trim() : "";
        this.items = new ArrayList<>(items);
    }

    public int getUserId() {
        return userId;
    }

    public String getStatus() {
        return status;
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

    public List<AdminOrderItemInput> getItems() {
        return items;
    }

    private String normalizeStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            return Order.STATUS_PENDING;
        }
        return status.trim().toLowerCase();
    }

    private void validateStatus(String status) {
        if (!Order.STATUS_PENDING.equals(status)
            && !Order.STATUS_SHIPPING.equals(status)
            && !Order.STATUS_COMPLETED.equals(status)
            && !Order.STATUS_CANCELLED.equals(status)) {
            throw new ValidationException("Invalid status. Must be pending, shipping, completed, or cancelled");
        }
    }
}
