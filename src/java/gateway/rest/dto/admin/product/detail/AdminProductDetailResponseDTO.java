package gateway.rest.dto.admin.product.detail;

import gateway.rest.dto.product.ProductResponseDTO;
import model.Product;

public class AdminProductDetailResponseDTO {
    public ProductResponseDTO product;

    public AdminProductDetailResponseDTO() {
        //
    }

    public AdminProductDetailResponseDTO(Product product) {
        this.product = new ProductResponseDTO(product);
    }
}
