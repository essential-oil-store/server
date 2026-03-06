package gateway.rest.dto.admin.product.list;

import java.math.BigDecimal;

public class AdminProductListRequestDTO {
    public Integer categoryId;
    public String status;
    public String createdFrom;
    public String createdTo;
    public BigDecimal minPrice;
    public BigDecimal maxPrice;
    public String keyword;
    public String orderBy;
    public String sortDirection;
    public Integer page;
    public Integer limit;
}
