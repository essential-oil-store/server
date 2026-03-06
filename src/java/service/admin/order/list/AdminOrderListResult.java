package service.admin.order.list;

import java.util.List;

import service.admin.order.view.AdminOrderView;

public class AdminOrderListResult {
    private final List<AdminOrderView> orders;
    private final int total;
    private final int limit;
    private final int offset;

    public AdminOrderListResult(List<AdminOrderView> orders, int total, int limit, int offset) {
        this.orders = orders;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    public List<AdminOrderView> getOrders() {
        return orders;
    }

    public int getTotal() {
        return total;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }
}
