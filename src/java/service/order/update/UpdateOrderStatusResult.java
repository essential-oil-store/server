package service.order.update;

import model.Order;

public class UpdateOrderStatusResult {
    private Order order;

    public UpdateOrderStatusResult(Order order) {
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }
}
