package gateway.rest.dto.admin.order.view;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.order.OrderItemResponseDTO;
import gateway.rest.dto.user.UserResponseDTO;
import model.Order;
import model.OrderItem;
import service.admin.order.view.AdminOrderView;
import util.DateTimeUtil;

public class AdminOrderResponseDTO {
    public int id;
    public UserResponseDTO user;
    public String status;
    public BigDecimal total;
    public String shippingAddress;
    public String shippingPhone;
    public String shippingName;
    public String notes;
    public String createdAt;
    public String updatedAt;
    public List<OrderItemResponseDTO> products;

    public AdminOrderResponseDTO() {
        //
    }

    public AdminOrderResponseDTO(AdminOrderView view) {
        this(view != null ? view.getOrder() : null, view != null ? view.getProducts() : null);
    }

    public AdminOrderResponseDTO(Order order, List<OrderItem> products) {
        if (order == null) {
            return;
        }

        this.id = order.getId();
        this.user = order.getUser() != null ? new UserResponseDTO(order.getUser()) : null;
        this.status = order.getStatus();
        this.total = order.getTotal();
        this.shippingAddress = order.getShippingAddress();
        this.shippingPhone = order.getShippingPhone();
        this.shippingName = order.getShippingName();
        this.notes = order.getNotes();
        this.createdAt = DateTimeUtil.formatAppOffsetDateTime(order.getCreatedAt());
        this.updatedAt = DateTimeUtil.formatAppOffsetDateTime(order.getUpdatedAt());

        this.products = new ArrayList<>();
        if (products != null) {
            for (OrderItem orderItem : products) {
                this.products.add(new OrderItemResponseDTO(orderItem));
            }
        }
    }
}
