package gateway.rest.dto.admin.product.create;

import gateway.rest.dto.product.ProductResponseDTO;
import model.Product;

public class AdminCreateProductResponseDTO {
    public ProductResponseDTO product;

    public AdminCreateProductResponseDTO() {
        //
    }

    public AdminCreateProductResponseDTO(Product product) {
        this.product = new ProductResponseDTO(product);
    }
}
