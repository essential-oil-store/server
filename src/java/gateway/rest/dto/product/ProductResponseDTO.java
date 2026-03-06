package gateway.rest.dto.product;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import gateway.rest.dto.category.CategoryResponseDTO;
import model.Product;
import util.UrlUtil;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductResponseDTO {
    public int id;
    public String name;
    public String shortDescription;
    /**
     * Full product description in Markdown format.
     */
    public String description;
    public BigDecimal price;
    public BigDecimal originalPrice;
    public String image;
    public CategoryResponseDTO category;
    public String status;
    public int stock;
    public int soldCount;

    public ProductResponseDTO() {
        //
    }

    public ProductResponseDTO(Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.shortDescription = product.getShortDescription();
        this.description = product.getDescription();
        this.price = product.getPrice();
        this.originalPrice = product.getOriginalPrice();
        this.image = UrlUtil.getAssetUrl(product.getImage());
        if (product.getCategory() != null) {
            this.category = new CategoryResponseDTO(product.getCategory());
        }
        this.status = product.getStatus();
        this.stock = product.getStock();
        this.soldCount = product.getSoldCount();
    }
}
