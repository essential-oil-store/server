package gateway.rest.dto.delivery.order.action;

import gateway.rest.dto.delivery.order.view.DeliveryOrderResponseDTO;
import service.delivery.order.view.DeliveryOrderView;

public class DeliveryOrderActionResponseDTO {
    public DeliveryOrderResponseDTO order;

    public DeliveryOrderActionResponseDTO() {
        //
    }

    public DeliveryOrderActionResponseDTO(DeliveryOrderView order) {
        this.order = new DeliveryOrderResponseDTO(order);
    }
}
