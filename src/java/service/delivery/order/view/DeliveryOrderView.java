package service.delivery.order.view;

import java.util.List;

import model.Order;
import model.OrderDelivery;
import model.OrderItem;

public class DeliveryOrderView {
    private final Order order;
    private final List<OrderItem> items;
    private final OrderDelivery currentDelivery;

    public DeliveryOrderView(Order order, List<OrderItem> items, OrderDelivery currentDelivery) {
        this.order = order;
        this.items = items;
        this.currentDelivery = currentDelivery;
    }

    public Order getOrder() {
        return order;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderDelivery getCurrentDelivery() {
        return currentDelivery;
    }
}
