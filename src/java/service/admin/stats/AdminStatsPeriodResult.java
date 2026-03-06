package service.admin.stats;

import java.math.BigDecimal;

public class AdminStatsPeriodResult {
    private final int totalUsers;
    private final int totalProducts;
    private final int totalOrders;
    private final BigDecimal totalRevenue;
    private final int periodUsers;
    private final int periodProducts;
    private final int periodOrders;
    private final int pendingOrders;
    private final int shippingOrders;
    private final int completedOrders;
    private final int cancelledOrders;
    private final BigDecimal periodRevenue;

    public AdminStatsPeriodResult(
        int totalUsers,
        int totalProducts,
        int totalOrders,
        BigDecimal totalRevenue,
        int periodUsers,
        int periodProducts,
        int periodOrders,
        int pendingOrders,
        int shippingOrders,
        int completedOrders,
        int cancelledOrders,
        BigDecimal periodRevenue
    ) {
        this.totalUsers = totalUsers;
        this.totalProducts = totalProducts;
        this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue;
        this.periodUsers = periodUsers;
        this.periodProducts = periodProducts;
        this.periodOrders = periodOrders;
        this.pendingOrders = pendingOrders;
        this.shippingOrders = shippingOrders;
        this.completedOrders = completedOrders;
        this.cancelledOrders = cancelledOrders;
        this.periodRevenue = periodRevenue;
    }

    public int getTotalUsers() {
        return totalUsers;
    }

    public int getTotalProducts() {
        return totalProducts;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public int getPeriodUsers() {
        return periodUsers;
    }

    public int getPeriodProducts() {
        return periodProducts;
    }

    public int getPeriodOrders() {
        return periodOrders;
    }

    public int getPendingOrders() {
        return pendingOrders;
    }

    public int getShippingOrders() {
        return shippingOrders;
    }

    public int getCompletedOrders() {
        return completedOrders;
    }

    public int getCancelledOrders() {
        return cancelledOrders;
    }

    public BigDecimal getPeriodRevenue() {
        return periodRevenue;
    }
}
