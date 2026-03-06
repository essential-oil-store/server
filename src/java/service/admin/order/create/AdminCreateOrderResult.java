package service.admin.order.create;

import service.admin.order.view.AdminOrderView;

public class AdminCreateOrderResult {
    private final AdminOrderView order;

    public AdminCreateOrderResult(AdminOrderView order) {
        this.order = order;
    }

    public AdminOrderView getOrder() {
        return order;
    }
}
