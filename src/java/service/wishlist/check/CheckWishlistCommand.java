package service.wishlist.check;

import exception.ValidationException;

public class CheckWishlistCommand {
    private int productId;

    public CheckWishlistCommand(int productId) throws ValidationException {
        if (productId <= 0) {
            throw new ValidationException("Product ID is required and must be positive");
        }
        this.productId = productId;
    }

    public int getProductId() {
        return productId;
    }
}
