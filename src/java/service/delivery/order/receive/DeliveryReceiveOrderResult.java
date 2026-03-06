package service.delivery.order.receive;

import service.delivery.order.view.DeliveryOrderView;

public class DeliveryReceiveOrderResult {
    private final DeliveryOrderView order;

    public DeliveryReceiveOrderResult(DeliveryOrderView order) {
        this.order = order;
    }

    public DeliveryOrderView getOrder() {
        return order;
    }
}
