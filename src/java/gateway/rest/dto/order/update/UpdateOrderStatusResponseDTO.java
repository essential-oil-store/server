package gateway.rest.dto.order.update;

import gateway.rest.dto.order.OrderResponseDTO;
import model.Order;

public class UpdateOrderStatusResponseDTO {
    public OrderResponseDTO order;

    public UpdateOrderStatusResponseDTO() {
    }

    public UpdateOrderStatusResponseDTO(Order order) {
        if (order != null) {
            this.order = new OrderResponseDTO(order);
        }
    }
}
