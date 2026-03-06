package service.delivery.order.listshipping;

import exception.ValidationException;

public class DeliveryShippingOrderListCommand {
    private final int deliveryUserId;
    private final int limit;
    private final int offset;

    public DeliveryShippingOrderListCommand(Integer deliveryUserId, Integer page, Integer limit) {
        if (deliveryUserId == null || deliveryUserId <= 0) {
            throw new ValidationException("deliveryUserId is required");
        }
        this.deliveryUserId = deliveryUserId;

        int normalizedPage = (page == null || page < 1) ? 1 : page;
        int normalizedLimit = (limit == null || limit < 1) ? 20 : Math.min(limit, 100);
        this.limit = normalizedLimit;
        this.offset = (normalizedPage - 1) * normalizedLimit;
    }

    public int getDeliveryUserId() {
        return deliveryUserId;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }
}
