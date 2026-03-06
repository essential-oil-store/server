package gateway.rest.dto.admin.order.list;

import java.math.BigDecimal;

public class AdminOrderListRequestDTO {
    public Integer userId;
    public String status;
    public String createdFrom;
    public String createdTo;
    public BigDecimal minTotal;
    public BigDecimal maxTotal;
    public String keyword;
    public String orderBy;
    public String sortDirection;
    public Integer page;
    public Integer limit;
}
