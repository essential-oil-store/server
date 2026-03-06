package service.order.update;

import exception.ValidationException;

public class UpdateOrderStatusCommand {
    private int orderId;
    private String action; // "cancel" or "deliver"

    public UpdateOrderStatusCommand(int orderId, String action) {
        if (orderId <= 0) {
            throw new ValidationException("Order ID is required and must be greater than 0");
        }
        
        if (action == null || action.trim().isEmpty()) {
            throw new ValidationException("Action is required");
        }
        
        String trimmedAction = action.trim().toLowerCase();
        if (!"cancel".equals(trimmedAction) && !"deliver".equals(trimmedAction)) {
            throw new ValidationException("Action must be either 'cancel' or 'deliver'");
        }
        
        this.orderId = orderId;
        this.action = trimmedAction;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getAction() {
        return action;
    }
}
