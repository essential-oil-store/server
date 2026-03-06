package service.admin.product.list;

import java.util.List;

import model.Product;

public class AdminProductListResult {
    private final List<Product> products;
    private final int total;
    private final int limit;
    private final int offset;

    public AdminProductListResult(List<Product> products, int total, int limit, int offset) {
        this.products = products;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    public List<Product> getProducts() {
        return products;
    }

    public int getTotal() {
        return total;
    }

    public int getLimit() {
        return limit;
    }

    public int getOffset() {
        return offset;
    }
}
