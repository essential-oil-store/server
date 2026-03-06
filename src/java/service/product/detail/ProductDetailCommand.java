package service.product.detail;

import exception.ValidationException;

public class ProductDetailCommand {
    private int id;

    public ProductDetailCommand(Integer id) throws ValidationException {
        if (id == null || id <= 0) {
            throw new ValidationException("Product ID is required");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
