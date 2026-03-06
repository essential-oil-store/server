package service.delivery.order.detail;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderdelivery.OrderDeliveryDAO;
import dao.orderitem.OrderItemDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Order;
import model.OrderDelivery;
import model.OrderItem;
import model.User;
import service.delivery.order.view.DeliveryOrderView;

@RequestScoped
public class DeliveryOrderDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    @Inject
    private OrderDeliveryDAO orderDeliveryDAO;

    public DeliveryOrderDetailResult execute(DeliveryOrderDetailCommand command, User deliveryUser)
        throws SQLException {
        try {
            dbManager.beginTransaction();

            Order order = orderDAO.findById(command.getOrderId());
            if (order == null) {
                throw new BusinessException("Order not found");
            }

            List<OrderItem> items = orderItemDAO.findByOrderId(order.getId());
            OrderDelivery currentDelivery = orderDeliveryDAO.findCurrentByOrderId(order.getId());
            List<OrderDelivery> history = orderDeliveryDAO.findHistoryByOrderId(order.getId());

            boolean canAccess = Order.STATUS_PENDING.equals(order.getStatus());
            if (!canAccess && currentDelivery != null && currentDelivery.getDeliveryUser() != null
                && currentDelivery.getDeliveryUser().getId() == deliveryUser.getId()) {
                canAccess = true;
            }

            if (!canAccess) {
                for (OrderDelivery row : history) {
                    if (row.getDeliveryUser() != null && row.getDeliveryUser().getId() == deliveryUser.getId()) {
                        canAccess = true;
                        break;
                    }
                }
            }

            if (!canAccess) {
                throw new BusinessException("Order not found");
            }

            dbManager.commitTransaction();
            return new DeliveryOrderDetailResult(
                new DeliveryOrderView(order, items, currentDelivery),
                history != null ? history : new ArrayList<>()
            );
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
