package gateway.rest.dto.cart;

import gateway.rest.dto.product.ProductResponseDTO;
import model.CartItem;

public class CartItemResponseDTO {
    public int id;
    public ProductResponseDTO product;
    public int quantity;

    public CartItemResponseDTO() {
    }

    public CartItemResponseDTO(CartItem cartItem) {
        this.id = cartItem.getId();
        if (cartItem.getProduct() != null) {
            this.product = new ProductResponseDTO(cartItem.getProduct());
        }
        this.quantity = cartItem.getQuantity();
    }
}
