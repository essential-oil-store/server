package gateway.rest.dto.order.create;

import gateway.rest.dto.order.OrderResponseDTO;
import model.Order;

public class CreateOrderResponseDTO {
    public OrderResponseDTO order;

    public CreateOrderResponseDTO() {
    }

    public CreateOrderResponseDTO(Order order) {
        if (order != null) {
            this.order = new OrderResponseDTO(order);
        }
    }
}
