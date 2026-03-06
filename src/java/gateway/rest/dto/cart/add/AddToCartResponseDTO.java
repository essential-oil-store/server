package gateway.rest.dto.cart.add;

import gateway.rest.dto.cart.CartItemResponseDTO;
import model.CartItem;

public class AddToCartResponseDTO {
    public CartItemResponseDTO cartItem;

    public AddToCartResponseDTO() {
    }

    public AddToCartResponseDTO(CartItem cartItem) {
        this.cartItem = new CartItemResponseDTO(cartItem);
    }
}
