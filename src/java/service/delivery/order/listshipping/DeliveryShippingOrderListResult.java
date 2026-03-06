package service.delivery.order.listshipping;

import java.util.List;

import service.delivery.order.view.DeliveryOrderView;

public class DeliveryShippingOrderListResult {
    private final List<DeliveryOrderView> orders;
    private final int total;
    private final int limit;
    private final int offset;

    public DeliveryShippingOrderListResult(List<DeliveryOrderView> orders, int total, int limit, int offset) {
        this.orders = orders;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    public List<DeliveryOrderView> getOrders() {
        return orders;
    }

    public int getTotal() {
        return total;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }
}
