package gateway.rest.dto.admin.order.list;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.admin.order.view.AdminOrderResponseDTO;
import service.admin.order.view.AdminOrderView;

public class AdminOrderListResponseDTO {
    public List<AdminOrderResponseDTO> orders;
    public PaginationResponseDTO pagination;

    public AdminOrderListResponseDTO() {
        //
    }

    public AdminOrderListResponseDTO(List<AdminOrderView> orders, int total, int limit, int offset) {
        this.orders = new ArrayList<>();
        for (AdminOrderView order : orders) {
            this.orders.add(new AdminOrderResponseDTO(order));
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }
}
