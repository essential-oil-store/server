package gateway.rest.dto.delivery.order.view;

import gateway.rest.dto.user.UserResponseDTO;
import model.OrderDelivery;
import util.DateTimeUtil;

public class DeliveryOrderAssignmentResponseDTO {
    public int id;
    public Integer orderId;
    public UserResponseDTO deliveryUser;
    public String status;
    public String note;
    public String assignedAt;
    public String releasedAt;

    public DeliveryOrderAssignmentResponseDTO() {
        //
    }

    public DeliveryOrderAssignmentResponseDTO(OrderDelivery delivery) {
        if (delivery == null) {
            return;
        }

        this.id = delivery.getId();
        this.orderId = delivery.getOrderId();
        this.deliveryUser = delivery.getDeliveryUser() != null ? new UserResponseDTO(delivery.getDeliveryUser()) : null;
        this.status = delivery.getStatus();
        this.note = delivery.getNote();
        this.assignedAt = DateTimeUtil.formatAppOffsetDateTime(delivery.getAssignedAt());
        this.releasedAt = DateTimeUtil.formatAppOffsetDateTime(delivery.getReleasedAt());
    }
}
