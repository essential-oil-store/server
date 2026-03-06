package service.order.list;

import java.util.List;

import model.Order;

public class OrderListResult {
    private List<Order> orders;

    public OrderListResult(List<Order> orders) {
        this.orders = orders;
    }

    public List<Order> getOrders() {
        return orders;
    }
}
