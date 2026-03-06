package gateway.rest.dto.cart.update;

import gateway.rest.dto.cart.CartItemResponseDTO;
import model.CartItem;

public class UpdateCartItemResponseDTO {
    public CartItemResponseDTO cartItem;

    public UpdateCartItemResponseDTO() {
    }

    public UpdateCartItemResponseDTO(CartItem cartItem) {
        this.cartItem = new CartItemResponseDTO(cartItem);
    }
}
