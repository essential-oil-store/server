package service.admin.stats;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.product.ProductDAO;
import dao.user.UserDAO;
import database.manager.DbManager;
import model.Order;

@RequestScoped
public class GetAdminStatsByPeriodService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    @Inject
    private ProductDAO productDAO;

    @Inject
    private OrderDAO orderDAO;

    public AdminStatsPeriodResult execute(GetAdminStatsByPeriodCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            AdminStatsDateRange dateRange = AdminStatsDateRange.fromPeriod(command.getPeriod());
            Instant startDate = dateRange.getStartDate();
            Instant endDate = dateRange.getEndDate();

            int totalUsers = userDAO.countAll();
            int totalProducts = productDAO.countAll();
            int totalOrders = orderDAO.countAll();
            BigDecimal totalRevenue = orderDAO.sumTotalByStatus(Order.STATUS_COMPLETED);

            int periodUsers = userDAO.countByDateRange(startDate, endDate);
            int periodProducts = productDAO.countByDateRange(startDate, endDate);
            int periodOrders = orderDAO.countByDateRange(startDate, endDate);
            int pendingOrders = orderDAO.countByStatusAndDateRange(Order.STATUS_PENDING, startDate, endDate);
            int shippingOrders = orderDAO.countByStatusAndDateRange(Order.STATUS_SHIPPING, startDate, endDate);
            int completedOrders = orderDAO.countByStatusAndDateRange(Order.STATUS_COMPLETED, startDate, endDate);
            int cancelledOrders = orderDAO.countByStatusAndDateRange(Order.STATUS_CANCELLED, startDate, endDate);
            BigDecimal periodRevenue = orderDAO.sumTotalByStatusAndDateRange(Order.STATUS_COMPLETED, startDate, endDate);

            dbManager.commitTransaction();
            return new AdminStatsPeriodResult(
                totalUsers,
                totalProducts,
                totalOrders,
                totalRevenue,
                periodUsers,
                periodProducts,
                periodOrders,
                pendingOrders,
                shippingOrders,
                completedOrders,
                cancelledOrders,
                periodRevenue
            );
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
