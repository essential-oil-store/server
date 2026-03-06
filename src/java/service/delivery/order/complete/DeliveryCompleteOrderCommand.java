package service.delivery.order.complete;

import exception.ValidationException;

public class DeliveryCompleteOrderCommand {
    private final int orderId;

    public DeliveryCompleteOrderCommand(Integer orderId) {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("orderId is required and must be greater than 0");
        }
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }
}
