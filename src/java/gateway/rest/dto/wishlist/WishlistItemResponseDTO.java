package gateway.rest.dto.wishlist;

import gateway.rest.dto.product.ProductResponseDTO;
import model.WishlistItem;

public class WishlistItemResponseDTO {
    public int id;
    public ProductResponseDTO product;

    public WishlistItemResponseDTO() {
    }

    public WishlistItemResponseDTO(WishlistItem wishlistItem) {
        this.id = wishlistItem.getId();
        if (wishlistItem.getProduct() != null) {
            this.product = new ProductResponseDTO(wishlistItem.getProduct());
        }
    }
}
