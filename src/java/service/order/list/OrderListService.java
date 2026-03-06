package service.order.list;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import database.manager.DbManager;
import model.Order;
import model.User;

@RequestScoped
public class OrderListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    public OrderListResult execute(OrderListCommand command, User user) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Order> orders = orderDAO.findByUserId(user.getId());

            dbManager.commitTransaction();
            return new OrderListResult(orders);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
