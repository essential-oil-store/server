package service.cart.update;

import exception.ValidationException;

public class UpdateCartItemCommand {
    private int cartItemId;
    private int quantity;

    public UpdateCartItemCommand(int cartItemId, int quantity) throws ValidationException {
        if (cartItemId <= 0) {
            throw new ValidationException("Cart item ID is required and must be positive");
        }
        if (quantity <= 0) {
            throw new ValidationException("Quantity must be greater than 0");
        }
        if (quantity > 100) {
            throw new ValidationException("Quantity cannot exceed 100");
        }
        this.cartItemId = cartItemId;
        this.quantity = quantity;
    }

    public int getCartItemId() {
        return cartItemId;
    }

    public int getQuantity() {
        return quantity;
    }
}
