package service.cart.update;

import model.CartItem;

public class UpdateCartItemResult {
    private CartItem cartItem;

    public UpdateCartItemResult(CartItem cartItem) {
        this.cartItem = cartItem;
    }

    public CartItem getCartItem() {
        return cartItem;
    }
}
