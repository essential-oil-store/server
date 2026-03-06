package gateway.rest.dto.admin.stats;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AdminStatsTotalResponseDTO {
    public int users;
    public int products;
    public int orders;
    public BigDecimal revenue;

    public AdminStatsTotalResponseDTO() {
        //
    }

    public AdminStatsTotalResponseDTO(
        int users,
        int products,
        int orders,
        BigDecimal revenue
    ) {
        this.users = users;
        this.products = products;
        this.orders = orders;
        this.revenue = revenue;
    }
}
