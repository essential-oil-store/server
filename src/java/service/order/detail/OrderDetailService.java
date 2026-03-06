package service.order.detail;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderitem.OrderItemDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Order;
import model.OrderItem;
import model.User;

@RequestScoped
public class OrderDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    public OrderDetailResult execute(OrderDetailCommand command, User user) throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            Order order = orderDAO.findById(command.getOrderId());
            if (order == null) {
                throw new BusinessException("Order not found");
            }

            if (order.getUser() == null || order.getUser().getId() != user.getId()) {
                throw new BusinessException("Order not found");
            }

            List<OrderItem> items = orderItemDAO.findByOrderId(order.getId());

            dbManager.commitTransaction();
            return new OrderDetailResult(order, items);
        } catch (BusinessException e) {
            dbManager.rollbackTransaction();
            throw e;
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
