package gateway.rest.dto.admin.stats;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AdminStatsPeriodDetailResponseDTO {
    public int users;
    public int products;
    public int orders;
    public int pendingOrders;
    public int shippingOrders;
    public int completedOrders;
    public int cancelledOrders;
    public BigDecimal revenue;

    public AdminStatsPeriodDetailResponseDTO() {
        //
    }

    public AdminStatsPeriodDetailResponseDTO(
        int users,
        int products,
        int orders,
        int pendingOrders,
        int shippingOrders,
        int completedOrders,
        int cancelledOrders,
        BigDecimal revenue
    ) {
        this.users = users;
        this.products = products;
        this.orders = orders;
        this.pendingOrders = pendingOrders;
        this.shippingOrders = shippingOrders;
        this.completedOrders = completedOrders;
        this.cancelledOrders = cancelledOrders;
        this.revenue = revenue;
    }
}
