package service.product.detail;

import model.Product;

public class ProductDetailResult {
    private Product product;

    public ProductDetailResult(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
