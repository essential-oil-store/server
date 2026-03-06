package service.admin.order.update;

import service.admin.order.view.AdminOrderView;

public class AdminUpdateOrderResult {
    private final AdminOrderView order;

    public AdminUpdateOrderResult(AdminOrderView order) {
        this.order = order;
    }

    public AdminOrderView getOrder() {
        return order;
    }
}
