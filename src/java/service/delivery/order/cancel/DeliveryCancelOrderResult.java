package service.delivery.order.cancel;

import service.delivery.order.view.DeliveryOrderView;

public class DeliveryCancelOrderResult {
    private final DeliveryOrderView order;

    public DeliveryCancelOrderResult(DeliveryOrderView order) {
        this.order = order;
    }

    public DeliveryOrderView getOrder() {
        return order;
    }
}
