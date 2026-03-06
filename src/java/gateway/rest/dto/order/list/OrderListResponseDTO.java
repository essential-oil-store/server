package gateway.rest.dto.order.list;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.order.OrderResponseDTO;
import model.Order;

public class OrderListResponseDTO {
    public List<OrderResponseDTO> orders;

    public OrderListResponseDTO() {
    }

    public OrderListResponseDTO(List<Order> orders) {
        this.orders = new ArrayList<>();
        for (Order order : orders) {
            this.orders.add(new OrderResponseDTO(order));
        }
    }
}
