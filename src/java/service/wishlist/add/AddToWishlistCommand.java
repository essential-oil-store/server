package service.wishlist.add;

import exception.ValidationException;

public class AddToWishlistCommand {
    private int productId;

    public AddToWishlistCommand(int productId) throws ValidationException {
        if (productId <= 0) {
            throw new ValidationException("Product ID is required and must be positive");
        }
        this.productId = productId;
    }

    public int getProductId() {
        return productId;
    }
}
