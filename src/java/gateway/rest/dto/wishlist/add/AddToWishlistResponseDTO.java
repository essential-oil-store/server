package gateway.rest.dto.wishlist.add;

import gateway.rest.dto.wishlist.WishlistItemResponseDTO;
import model.WishlistItem;

public class AddToWishlistResponseDTO {
    public WishlistItemResponseDTO wishlistItem;

    public AddToWishlistResponseDTO() {
    }

    public AddToWishlistResponseDTO(WishlistItem wishlistItem) {
        this.wishlistItem = new WishlistItemResponseDTO(wishlistItem);
    }
}
