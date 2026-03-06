package service.delivery.order.detail;

import exception.ValidationException;

public class DeliveryOrderDetailCommand {
    private final int orderId;

    public DeliveryOrderDetailCommand(Integer orderId) {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("id is required and must be greater than 0");
        }
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }
}
