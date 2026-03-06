package service.cart.remove;

import exception.ValidationException;

public class RemoveCartItemCommand {
    private int cartItemId;

    public RemoveCartItemCommand(int cartItemId) throws ValidationException {
        if (cartItemId <= 0) {
            throw new ValidationException("Cart item ID is required and must be positive");
        }
        this.cartItemId = cartItemId;
    }

    public int getCartItemId() {
        return cartItemId;
    }
}
