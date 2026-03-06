package service.cart.add;

import exception.ValidationException;

public class AddToCartCommand {
    private int productId;
    private int quantity;

    public AddToCartCommand(int productId, int quantity) throws ValidationException {
        if (productId <= 0) {
            throw new ValidationException("Product ID is required and must be positive");
        }
        if (quantity <= 0) {
            throw new ValidationException("Quantity must be greater than 0");
        }
        if (quantity > 100) {
            throw new ValidationException("Quantity cannot exceed 100");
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
