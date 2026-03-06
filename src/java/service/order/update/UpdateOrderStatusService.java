package service.order.update;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Order;
import model.User;
import util.AppTimeUtil;

@RequestScoped
public class UpdateOrderStatusService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    public UpdateOrderStatusResult execute(UpdateOrderStatusCommand command, User user)
        throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            Order order = orderDAO.findById(command.getOrderId());
            if (order == null) {
                throw new BusinessException("Order not found");
            }

            if (order.getUser() == null || order.getUser().getId() != user.getId()) {
                throw new BusinessException("Order not found");
            }

            String currentStatus = order.getStatus();
            String newStatus = null;

            if ("cancel".equals(command.getAction())) {
                if (!Order.STATUS_PENDING.equals(currentStatus)) {
                    throw new BusinessException("Only pending orders can be cancelled");
                }
                newStatus = Order.STATUS_CANCELLED;
            } else if ("deliver".equals(command.getAction())) {
                if (!Order.STATUS_SHIPPING.equals(currentStatus)) {
                    throw new BusinessException("Only shipping orders can be marked as completed");
                }
                newStatus = Order.STATUS_COMPLETED;
            }

            order.setStatus(newStatus);
            order.setUpdatedAt(AppTimeUtil.now());
            Order updatedOrder = orderDAO.update(order);

            dbManager.commitTransaction();
            return new UpdateOrderStatusResult(updatedOrder);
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
