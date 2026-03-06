package service.cart.add;

import model.CartItem;

public class AddToCartResult {
    private CartItem cartItem;

    public AddToCartResult(CartItem cartItem) {
        this.cartItem = cartItem;
    }

    public CartItem getCartItem() {
        return cartItem;
    }
}
