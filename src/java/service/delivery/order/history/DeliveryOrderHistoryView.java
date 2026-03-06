package service.delivery.order.history;

import model.Order;
import model.OrderDelivery;

public class DeliveryOrderHistoryView {
    private final Order order;
    private final OrderDelivery assignment;

    public DeliveryOrderHistoryView(Order order, OrderDelivery assignment) {
        this.order = order;
        this.assignment = assignment;
    }

    public Order getOrder() {
        return order;
    }

    public OrderDelivery getAssignment() {
        return assignment;
    }
}
