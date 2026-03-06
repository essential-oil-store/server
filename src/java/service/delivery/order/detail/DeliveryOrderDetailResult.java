package service.delivery.order.detail;

import java.util.List;

import model.OrderDelivery;
import service.delivery.order.view.DeliveryOrderView;

public class DeliveryOrderDetailResult {
    private final DeliveryOrderView order;
    private final List<OrderDelivery> deliveryHistory;

    public DeliveryOrderDetailResult(DeliveryOrderView order, List<OrderDelivery> deliveryHistory) {
        this.order = order;
        this.deliveryHistory = deliveryHistory;
    }

    public DeliveryOrderView getOrder() {
        return order;
    }

    public List<OrderDelivery> getDeliveryHistory() {
        return deliveryHistory;
    }
}
