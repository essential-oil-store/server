package service.admin.product.update;

import model.Product;

public class AdminUpdateProductResult {
    private final Product product;

    public AdminUpdateProductResult(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
