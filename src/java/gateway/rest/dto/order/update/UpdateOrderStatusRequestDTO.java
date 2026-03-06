package gateway.rest.dto.order.update;

public class UpdateOrderStatusRequestDTO {
    public int orderId;
    public String action; // "cancel" or "deliver"
}
