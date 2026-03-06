package service.admin.order.delete;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderitem.OrderItemDAO;
import database.manager.DbManager;

@RequestScoped
public class AdminDeleteOrdersService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    public AdminDeleteOrdersResult execute(AdminDeleteOrdersCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            for (Integer orderId : command.getOrderIds()) {
                orderItemDAO.deleteByOrderId(orderId);
            }
            int deletedCount = orderDAO.deleteByIds(command.getOrderIds());

            dbManager.commitTransaction();
            return new AdminDeleteOrdersResult(command.getOrderIds().size(), deletedCount);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
