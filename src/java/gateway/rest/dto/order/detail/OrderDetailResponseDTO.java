package gateway.rest.dto.order.detail;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.order.OrderResponseDTO;
import gateway.rest.dto.order.OrderItemResponseDTO;
import model.Order;
import model.OrderItem;

public class OrderDetailResponseDTO {
    public OrderResponseDTO order;
    public List<OrderItemResponseDTO> items;

    public OrderDetailResponseDTO() {
    }

    public OrderDetailResponseDTO(Order order, List<OrderItem> items) {
        if (order != null) {
            this.order = new OrderResponseDTO(order);
        }
        this.items = new ArrayList<>();
        for (OrderItem item : items) {
            this.items.add(new OrderItemResponseDTO(item));
        }
    }
}
