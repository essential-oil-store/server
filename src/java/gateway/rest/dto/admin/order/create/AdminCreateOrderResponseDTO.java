package gateway.rest.dto.admin.order.create;

import gateway.rest.dto.admin.order.view.AdminOrderResponseDTO;
import service.admin.order.view.AdminOrderView;

public class AdminCreateOrderResponseDTO {
    public AdminOrderResponseDTO order;

    public AdminCreateOrderResponseDTO() {
        //
    }

    public AdminCreateOrderResponseDTO(AdminOrderView order) {
        this.order = order != null ? new AdminOrderResponseDTO(order) : null;
    }
}
