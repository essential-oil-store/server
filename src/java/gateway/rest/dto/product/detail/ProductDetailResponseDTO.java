package gateway.rest.dto.product.detail;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import gateway.rest.dto.product.ProductResponseDTO;
import model.Product;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDetailResponseDTO {
    public ProductResponseDTO product;

    public ProductDetailResponseDTO() {
        //
    }

    public ProductDetailResponseDTO(Product product) {
        this.product = new ProductResponseDTO(product);
    }
}
