package gateway.rest.dto.order;

import java.math.BigDecimal;

import model.Order;
import util.DateTimeUtil;

public class OrderResponseDTO {
    public int id;
    public Integer userId;
    public String userEmail;
    public String userFullName;
    public String status;
    public BigDecimal total;
    public String shippingAddress;
    public String shippingPhone;
    public String shippingName;
    public String notes;
    public String createdAt;
    public String updatedAt;

    public OrderResponseDTO() {
    }

    public OrderResponseDTO(Order order) {
        this.id = order.getId();
        if (order.getUser() != null) {
            this.userId = order.getUser().getId();
            this.userEmail = order.getUser().getEmail();
            this.userFullName = order.getUser().getFullName();
        }
        this.status = order.getStatus();
        this.total = order.getTotal();
        this.shippingAddress = order.getShippingAddress();
        this.shippingPhone = order.getShippingPhone();
        this.shippingName = order.getShippingName();
        this.notes = order.getNotes();
        this.createdAt = DateTimeUtil.formatAppOffsetDateTime(order.getCreatedAt());
        this.updatedAt = DateTimeUtil.formatAppOffsetDateTime(order.getUpdatedAt());
    }
}
