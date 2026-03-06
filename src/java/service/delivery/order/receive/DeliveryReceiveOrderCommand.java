package service.delivery.order.receive;

import exception.ValidationException;

public class DeliveryReceiveOrderCommand {
    private final int orderId;

    public DeliveryReceiveOrderCommand(Integer orderId) {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("orderId is required and must be greater than 0");
        }
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }
}
