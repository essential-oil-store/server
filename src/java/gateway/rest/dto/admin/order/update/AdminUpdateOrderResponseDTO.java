package gateway.rest.dto.admin.order.update;

import gateway.rest.dto.admin.order.view.AdminOrderResponseDTO;
import service.admin.order.view.AdminOrderView;

public class AdminUpdateOrderResponseDTO {
    public AdminOrderResponseDTO order;

    public AdminUpdateOrderResponseDTO() {
        //
    }

    public AdminUpdateOrderResponseDTO(AdminOrderView order) {
        this.order = order != null ? new AdminOrderResponseDTO(order) : null;
    }
}
