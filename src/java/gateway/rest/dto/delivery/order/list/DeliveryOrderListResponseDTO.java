package gateway.rest.dto.delivery.order.list;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.delivery.order.view.DeliveryOrderResponseDTO;
import service.delivery.order.view.DeliveryOrderView;

public class DeliveryOrderListResponseDTO {
    public List<DeliveryOrderResponseDTO> orders;
    public PaginationResponseDTO pagination;

    public DeliveryOrderListResponseDTO() {
        //
    }

    public DeliveryOrderListResponseDTO(List<DeliveryOrderView> orders, int total, int limit, int offset) {
        this.orders = new ArrayList<>();
        if (orders != null) {
            for (DeliveryOrderView order : orders) {
                this.orders.add(new DeliveryOrderResponseDTO(order));
            }
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }
}
