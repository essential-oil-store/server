package gateway.rest.dto.admin.product.update;

import gateway.rest.dto.product.ProductResponseDTO;
import model.Product;

public class AdminUpdateProductResponseDTO {
    public ProductResponseDTO product;

    public AdminUpdateProductResponseDTO() {
        //
    }

    public AdminUpdateProductResponseDTO(Product product) {
        this.product = new ProductResponseDTO(product);
    }
}
