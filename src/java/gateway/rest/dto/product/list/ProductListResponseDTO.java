package gateway.rest.dto.product.list;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import gateway.rest.dto.product.ProductResponseDTO;
import model.Product;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductListResponseDTO {
    public List<ProductResponseDTO> products;
    public PaginationResponseDTO pagination;

    public ProductListResponseDTO() {
        //
    }

    public ProductListResponseDTO(List<Product> products, int total, int limit, int offset) {
        this.products = new ArrayList<>();
        for (Product product : products) {
            this.products.add(new ProductResponseDTO(product));
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }

    public static class PaginationResponseDTO {
        public int total;
        public int limit;
        public int offset;
        public int page;
        public int totalPages;

        public PaginationResponseDTO() {
            //
        }

        public PaginationResponseDTO(int total, int limit, int offset) {
            this.total = total;
            this.limit = limit;
            this.offset = offset;
            this.page = (offset / limit) + 1;
            this.totalPages = (int) Math.ceil((double) total / limit);
        }
    }
}
