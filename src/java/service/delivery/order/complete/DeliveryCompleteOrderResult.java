package service.delivery.order.complete;

import service.delivery.order.view.DeliveryOrderView;

public class DeliveryCompleteOrderResult {
    private final DeliveryOrderView order;

    public DeliveryCompleteOrderResult(DeliveryOrderView order) {
        this.order = order;
    }

    public DeliveryOrderView getOrder() {
        return order;
    }
}
