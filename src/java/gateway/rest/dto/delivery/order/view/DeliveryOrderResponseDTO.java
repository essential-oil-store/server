package gateway.rest.dto.delivery.order.view;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.order.OrderItemResponseDTO;
import gateway.rest.dto.user.UserResponseDTO;
import model.Order;
import model.OrderItem;
import service.delivery.order.view.DeliveryOrderView;
import util.DateTimeUtil;

public class DeliveryOrderResponseDTO {
    public int id;
    public UserResponseDTO customer;
    public String status;
    public BigDecimal total;
    public String shippingAddress;
    public String shippingPhone;
    public String shippingName;
    public String notes;
    public String createdAt;
    public String updatedAt;
    public List<OrderItemResponseDTO> products;
    public DeliveryOrderAssignmentResponseDTO currentDelivery;

    public DeliveryOrderResponseDTO() {
        //
    }

    public DeliveryOrderResponseDTO(DeliveryOrderView view) {
        this(view != null ? view.getOrder() : null, view != null ? view.getItems() : null, view != null ? view.getCurrentDelivery() : null);
    }

    public DeliveryOrderResponseDTO(Order order, List<OrderItem> items, model.OrderDelivery currentDelivery) {
        if (order == null) {
            return;
        }

        this.id = order.getId();
        this.customer = order.getUser() != null ? new UserResponseDTO(order.getUser()) : null;
        this.status = order.getStatus();
        this.total = order.getTotal();
        this.shippingAddress = order.getShippingAddress();
        this.shippingPhone = order.getShippingPhone();
        this.shippingName = order.getShippingName();
        this.notes = order.getNotes();
        this.createdAt = DateTimeUtil.formatAppOffsetDateTime(order.getCreatedAt());
        this.updatedAt = DateTimeUtil.formatAppOffsetDateTime(order.getUpdatedAt());

        this.products = new ArrayList<>();
        if (items != null) {
            for (OrderItem item : items) {
                this.products.add(new OrderItemResponseDTO(item));
            }
        }

        this.currentDelivery = new DeliveryOrderAssignmentResponseDTO(currentDelivery);
    }
}
