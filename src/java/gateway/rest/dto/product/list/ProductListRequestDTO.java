package gateway.rest.dto.product.list;

import java.math.BigDecimal;

public class ProductListRequestDTO {
    public String search;
    public Integer categoryId;
    public Boolean recursive;
    public String status;
    public BigDecimal minPrice;
    public BigDecimal maxPrice;
    public String orderBy;
    public String sortDirection;
    public Integer limit;
    public Integer offset;
}
