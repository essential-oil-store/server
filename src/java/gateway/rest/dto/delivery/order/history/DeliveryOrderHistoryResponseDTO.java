package gateway.rest.dto.delivery.order.history;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.delivery.order.list.PaginationResponseDTO;
import service.delivery.order.history.DeliveryOrderHistoryView;

public class DeliveryOrderHistoryResponseDTO {
    public List<DeliveryOrderHistoryItemResponseDTO> records;
    public PaginationResponseDTO pagination;

    public DeliveryOrderHistoryResponseDTO() {
        //
    }

    public DeliveryOrderHistoryResponseDTO(List<DeliveryOrderHistoryView> records, int total, int limit, int offset) {
        this.records = new ArrayList<>();
        if (records != null) {
            for (DeliveryOrderHistoryView item : records) {
                this.records.add(new DeliveryOrderHistoryItemResponseDTO(item));
            }
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }
}
