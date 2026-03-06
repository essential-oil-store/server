package service.admin.order.view;

import java.util.List;

import model.Order;
import model.OrderItem;

public class AdminOrderView {
    private final Order order;
    private final List<OrderItem> products;

    public AdminOrderView(Order order, List<OrderItem> products) {
        this.order = order;
        this.products = products;
    }

    public Order getOrder() {
        return order;
    }

    public List<OrderItem> getProducts() {
        return products;
    }
}
