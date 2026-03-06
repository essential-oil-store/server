package service.admin.product.detail;

import model.Product;

public class AdminProductDetailResult {
    private final Product product;

    public AdminProductDetailResult(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
