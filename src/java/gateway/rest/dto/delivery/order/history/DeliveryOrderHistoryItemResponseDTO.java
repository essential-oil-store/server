package gateway.rest.dto.delivery.order.history;

import gateway.rest.dto.delivery.order.view.DeliveryOrderAssignmentResponseDTO;
import gateway.rest.dto.order.OrderResponseDTO;
import service.delivery.order.history.DeliveryOrderHistoryView;

public class DeliveryOrderHistoryItemResponseDTO {
    public OrderResponseDTO order;
    public DeliveryOrderAssignmentResponseDTO assignment;

    public DeliveryOrderHistoryItemResponseDTO() {
        //
    }

    public DeliveryOrderHistoryItemResponseDTO(DeliveryOrderHistoryView view) {
        this.order = view != null && view.getOrder() != null ? new OrderResponseDTO(view.getOrder()) : null;
        this.assignment = view != null ? new DeliveryOrderAssignmentResponseDTO(view.getAssignment()) : null;
    }
}
