package service.order.detail;

import exception.ValidationException;

public class OrderDetailCommand {
    private int orderId;

    public OrderDetailCommand(Integer orderId) throws ValidationException {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("Order ID is required");
        }
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }
}
