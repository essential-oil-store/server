package service.admin.order.item;

import exception.ValidationException;

public class AdminOrderItemInput {
    private final int productId;
    private final int quantity;

    public AdminOrderItemInput(Integer productId, Integer quantity) {
        if (productId == null || productId <= 0) {
            throw new ValidationException("Each item.productId must be greater than 0");
        }
        if (quantity == null || quantity <= 0) {
            throw new ValidationException("Each item.quantity must be greater than 0");
        }
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }
}
