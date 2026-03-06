package service.product.list;

import java.util.List;

import model.Product;

public class ProductListResult {
    private List<Product> products;
    private int total;
    private int limit;
    private int offset;

    public ProductListResult(List<Product> products, int total, int limit, int offset) {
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

    public int getPage() {
        return (offset / limit) + 1;
    }

    public int getTotalPages() {
        return (int) Math.ceil((double) total / limit);
    }
}
