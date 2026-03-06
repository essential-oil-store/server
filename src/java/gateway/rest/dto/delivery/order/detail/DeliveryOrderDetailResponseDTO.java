package gateway.rest.dto.delivery.order.detail;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.delivery.order.view.DeliveryOrderAssignmentResponseDTO;
import gateway.rest.dto.delivery.order.view.DeliveryOrderResponseDTO;
import model.OrderDelivery;
import service.delivery.order.detail.DeliveryOrderDetailResult;

public class DeliveryOrderDetailResponseDTO {
    public DeliveryOrderResponseDTO order;
    public List<DeliveryOrderAssignmentResponseDTO> deliveryHistory;

    public DeliveryOrderDetailResponseDTO() {
        //
    }

    public DeliveryOrderDetailResponseDTO(DeliveryOrderDetailResult result) {
        this.order = result != null ? new DeliveryOrderResponseDTO(result.getOrder()) : null;
        this.deliveryHistory = new ArrayList<>();

        if (result != null && result.getDeliveryHistory() != null) {
            for (OrderDelivery item : result.getDeliveryHistory()) {
                this.deliveryHistory.add(new DeliveryOrderAssignmentResponseDTO(item));
            }
        }
    }
}
