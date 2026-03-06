package service.admin.order.detail;

import exception.ValidationException;

public class AdminOrderDetailCommand {
    private final int orderId;

    public AdminOrderDetailCommand(Integer orderId) {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("Order ID is required");
        }
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }
}
