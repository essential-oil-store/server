package gateway.rest.dto.admin.product.list;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.product.ProductResponseDTO;
import model.Product;

public class AdminProductListResponseDTO {
    public List<ProductResponseDTO> products;
    public PaginationResponseDTO pagination;

    public AdminProductListResponseDTO() {
        //
    }

    public AdminProductListResponseDTO(List<Product> products, int total, int limit, int offset) {
        this.products = new ArrayList<>();
        for (Product product : products) {
            this.products.add(new ProductResponseDTO(product));
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }
}
