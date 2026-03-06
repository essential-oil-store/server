package gateway.rest.dto.order;

import java.math.BigDecimal;

import gateway.rest.dto.product.ProductResponseDTO;
import model.OrderItem;
import util.DateTimeUtil;

public class OrderItemResponseDTO {
    public int id;
    public ProductResponseDTO product;
    public int quantity;
    public BigDecimal price;
    public String createdAt;
    public String updatedAt;

    public OrderItemResponseDTO() {
    }

    public OrderItemResponseDTO(OrderItem orderItem) {
        this.id = orderItem.getId();
        this.product = orderItem.getProduct() != null ? new ProductResponseDTO(orderItem.getProduct()) : null;
        this.quantity = orderItem.getQuantity();
        this.price = orderItem.getPrice();
        this.createdAt = DateTimeUtil.formatAppOffsetDateTime(orderItem.getCreatedAt());
        this.updatedAt = DateTimeUtil.formatAppOffsetDateTime(orderItem.getUpdatedAt());
    }
}
