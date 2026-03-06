package gateway.rest.dto.admin.order.detail;

import gateway.rest.dto.admin.order.view.AdminOrderResponseDTO;
import service.admin.order.view.AdminOrderView;

public class AdminOrderDetailResponseDTO {
    public AdminOrderResponseDTO order;

    public AdminOrderDetailResponseDTO() {
        //
    }

    public AdminOrderDetailResponseDTO(AdminOrderView order) {
        this.order = order != null ? new AdminOrderResponseDTO(order) : null;
    }
}
