package service.delivery.order.history;

import exception.ValidationException;
import model.Order;
import model.OrderDelivery;

public class DeliveryOrderHistoryCommand {
    private final int deliveryUserId;
    private final String assignmentStatus;
    private final String orderStatus;
    private final int limit;
    private final int offset;

    public DeliveryOrderHistoryCommand(Integer deliveryUserId, String assignmentStatus, String orderStatus, Integer page, Integer limit) {
        if (deliveryUserId == null || deliveryUserId <= 0) {
            throw new ValidationException("deliveryUserId is required");
        }
        this.deliveryUserId = deliveryUserId;

        this.assignmentStatus = normalize(assignmentStatus);
        validateAssignmentStatus(this.assignmentStatus);

        this.orderStatus = normalize(orderStatus);
        validateOrderStatus(this.orderStatus);

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);
        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    public int getDeliveryUserId() {
        return deliveryUserId;
    }

    public String getAssignmentStatus() {
        return assignmentStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }

    private String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim().toLowerCase();
    }

    private void validateAssignmentStatus(String status) {
        if (status == null) {
            return;
        }
        if (!OrderDelivery.STATUS_SHIPPING.equals(status)
            && !OrderDelivery.STATUS_COMPLETED.equals(status)
            && !OrderDelivery.STATUS_CANCELLED.equals(status)) {
            throw new ValidationException("Invalid assignmentStatus. Must be shipping, completed, or cancelled");
        }
    }

    private void validateOrderStatus(String status) {
        if (status == null) {
            return;
        }
        if (!Order.STATUS_PENDING.equals(status)
            && !Order.STATUS_SHIPPING.equals(status)
            && !Order.STATUS_COMPLETED.equals(status)
            && !Order.STATUS_CANCELLED.equals(status)) {
            throw new ValidationException("Invalid orderStatus. Must be pending, shipping, completed, or cancelled");
        }
    }
}
