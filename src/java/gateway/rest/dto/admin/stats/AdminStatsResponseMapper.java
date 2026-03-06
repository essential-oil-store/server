package gateway.rest.dto.admin.stats;

import service.admin.stats.AdminStatsPeriodResult;
import service.admin.stats.AdminStatsPeriod;

public final class AdminStatsResponseMapper {
    private AdminStatsResponseMapper() {
        //
    }

    public static AdminStatsPeriodResponseDTO toPeriodResponse(AdminStatsPeriodResult result, AdminStatsPeriod period) {
        AdminStatsTotalResponseDTO total = new AdminStatsTotalResponseDTO(
            result.getTotalUsers(),
            result.getTotalProducts(),
            result.getTotalOrders(),
            result.getTotalRevenue()
        );

        AdminStatsPeriodDetailResponseDTO periodStats = new AdminStatsPeriodDetailResponseDTO(
            result.getPeriodUsers(),
            result.getPeriodProducts(),
            result.getPeriodOrders(),
            result.getPendingOrders(),
            result.getShippingOrders(),
            result.getCompletedOrders(),
            result.getCancelledOrders(),
            result.getPeriodRevenue()
        );

        return new AdminStatsPeriodResponseDTO(
            period.name().toLowerCase(),
            total,
            periodStats
        );
    }
}
