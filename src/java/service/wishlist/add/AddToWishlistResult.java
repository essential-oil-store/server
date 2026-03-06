package service.wishlist.add;

import model.WishlistItem;

public class AddToWishlistResult {
    private WishlistItem wishlistItem;

    public AddToWishlistResult(WishlistItem wishlistItem) {
        this.wishlistItem = wishlistItem;
    }

    public WishlistItem getWishlistItem() {
        return wishlistItem;
    }
}
