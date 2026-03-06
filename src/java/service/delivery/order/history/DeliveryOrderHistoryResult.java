package service.delivery.order.history;

import java.util.List;

public class DeliveryOrderHistoryResult {
    private final List<DeliveryOrderHistoryView> records;
    private final int total;
    private final int limit;
    private final int offset;

    public DeliveryOrderHistoryResult(List<DeliveryOrderHistoryView> records, int total, int limit, int offset) {
        this.records = records;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    public List<DeliveryOrderHistoryView> getRecords() {
        return records;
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
