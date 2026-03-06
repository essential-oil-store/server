package service.order.create;

import model.Order;

public class CreateOrderResult {
    private Order order;

    public CreateOrderResult(Order order) {
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }
}
