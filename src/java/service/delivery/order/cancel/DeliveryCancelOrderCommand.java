package service.delivery.order.cancel;

import exception.ValidationException;

public class DeliveryCancelOrderCommand {
    private final int orderId;
    private final String note;

    public DeliveryCancelOrderCommand(Integer orderId, String note) {
        if (orderId == null || orderId <= 0) {
            throw new ValidationException("orderId is required and must be greater than 0");
        }
        this.orderId = orderId;
        this.note = (note == null || note.trim().isEmpty()) ? null : note.trim();
    }

    public int getOrderId() {
        return orderId;
    }

    public String getNote() {
        return note;
    }
}
