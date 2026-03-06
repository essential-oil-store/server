package gateway.rest.dto.admin.product.create;

import java.math.BigDecimal;

public class AdminCreateProductRequestDTO {
    public String name;
    public String shortDescription;
    public String description;
    public BigDecimal price;
    public BigDecimal originalPrice;
    public String image;
    public Integer categoryId;
    public String status;
    public Integer stock;
    public Integer soldCount;
}
