package service.order.detail;

import java.util.List;

import model.Order;
import model.OrderItem;

public class OrderDetailResult {
    private Order order;
    private List<OrderItem> items;

    public OrderDetailResult(Order order, List<OrderItem> items) {
        this.order = order;
        this.items = items;
    }

    public Order getOrder() {
        return order;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}
