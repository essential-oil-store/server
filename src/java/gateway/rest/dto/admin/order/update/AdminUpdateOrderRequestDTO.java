package gateway.rest.dto.admin.order.update;

import java.util.List;

import gateway.rest.dto.admin.order.item.AdminOrderItemRequestDTO;

public class AdminUpdateOrderRequestDTO {
    public Integer orderId;
    public String status;
    public String shippingAddress;
    public String shippingPhone;
    public String shippingName;
    public String notes;
    public List<AdminOrderItemRequestDTO> items;
}
