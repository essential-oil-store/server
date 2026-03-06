package service.admin.order.update;

import java.util.ArrayList;
import java.util.List;

import exception.ValidationException;
import model.Order;
import service.admin.order.item.AdminOrderItemInput;

public class AdminUpdateOrderCommand {
    private final int orderId;
    private final String status;
    private final String shippingAddress;
    private final String shippingPhone;
    private final String shippingName;
    private final String notes;
    private final List<AdminOrderItemInput> items;

    public AdminUpdateOrderCommand(
        Integer orderId,
        String status,
        String shippingAddress,
        String shippingPhone,
        String shippingName,
        String notes,
        List<AdminOrderItemInput> items
    ) {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("orderId is required");
        }
        this.orderId = orderId;

        String normalizedStatus = status != null && !status.trim().isEmpty() ? status.trim().toLowerCase() : null;
        validateStatus(normalizedStatus);
        this.status = normalizedStatus;

        this.shippingAddress = trimToNull(shippingAddress);
        this.shippingPhone = trimToNull(shippingPhone);
        this.shippingName = trimToNull(shippingName);
        this.notes = notes != null ? notes.trim() : null;
        if (items == null || items.isEmpty()) {
            throw new ValidationException("items is required");
        }
        this.items = new ArrayList<>(items);

    }

    public int getOrderId() {
        return orderId;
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

    private String trimToNull(String value) {
        if (value == null) return null;
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private void validateStatus(String status) {
        if (status == null) {
            return;
        }
        if (!Order.STATUS_PENDING.equals(status)
            && !Order.STATUS_SHIPPING.equals(status)
            && !Order.STATUS_COMPLETED.equals(status)
            && !Order.STATUS_CANCELLED.equals(status)) {
            throw new ValidationException("Invalid status. Must be pending, shipping, completed, or cancelled");
        }
    }
}
