package service.admin.product.detail;

import exception.ValidationException;

public class AdminProductDetailCommand {
    private final int productId;

    public AdminProductDetailCommand(Integer productId) {
        if (productId == null || productId <= 0) {
            throw new ValidationException("id is required and must be greater than 0");
        }
        this.productId = productId;
    }

    public int getProductId() {
        return productId;
    }
}
