package service.admin.order.detail;

import service.admin.order.view.AdminOrderView;

public class AdminOrderDetailResult {
    private final AdminOrderView order;

    public AdminOrderDetailResult(AdminOrderView order) {
        this.order = order;
    }

    public AdminOrderView getOrder() {
        return order;
    }
}
