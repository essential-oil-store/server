package service.wishlist.remove;

import exception.ValidationException;

public class RemoveFromWishlistCommand {
    private int productId;

    public RemoveFromWishlistCommand(int productId) throws ValidationException {
        if (productId <= 0) {
            throw new ValidationException("Product ID is required and must be positive");
        }
        this.productId = productId;
    }

    public int getProductId() {
        return productId;
    }
}
