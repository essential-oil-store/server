package service.admin.product.create;

import model.Product;

public class AdminCreateProductResult {
    private final Product product;

    public AdminCreateProductResult(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
