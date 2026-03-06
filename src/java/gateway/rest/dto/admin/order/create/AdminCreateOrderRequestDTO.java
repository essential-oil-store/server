package gateway.rest.dto.admin.order.create;

import java.util.List;

import gateway.rest.dto.admin.order.item.AdminOrderItemRequestDTO;

public class AdminCreateOrderRequestDTO {
    public Integer userId;
    public String status;
    public String shippingAddress;
    public String shippingPhone;
    public String shippingName;
    public String notes;
    public List<AdminOrderItemRequestDTO> items;
}
