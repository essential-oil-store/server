package service.delivery.order.cancel;

import java.sql.SQLException;
import java.time.Instant;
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
import util.AppTimeUtil;

@RequestScoped
public class DeliveryCancelOrderService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    @Inject
    private OrderDeliveryDAO orderDeliveryDAO;

    public DeliveryCancelOrderResult execute(DeliveryCancelOrderCommand command, User deliveryUser)
        throws SQLException {
        try {
            dbManager.beginTransaction();

            Order order = orderDAO.findById(command.getOrderId());
            if (order == null) {
                throw new BusinessException("Order not found");
            }
            if (!Order.STATUS_SHIPPING.equals(order.getStatus())) {
                throw new BusinessException("Only shipping orders can be cancelled back to pending");
            }

            OrderDelivery currentDelivery = orderDeliveryDAO.findCurrentByOrderIdAndDeliveryUserId(order.getId(), deliveryUser.getId());
            if (currentDelivery == null) {
                throw new BusinessException("You are not assigned to this order");
            }

            Instant now = AppTimeUtil.now();
            currentDelivery.setStatus(OrderDelivery.STATUS_CANCELLED);
            currentDelivery.setReleasedAt(now);
            currentDelivery.setUpdatedAt(now);
            currentDelivery.setNote(command.getNote() != null ? command.getNote() : "Order cancelled by delivery user");
            orderDeliveryDAO.update(currentDelivery);

            // keep order status in sync in application layer (no DB trigger)
            orderDAO.updateStatusById(order.getId(), Order.STATUS_PENDING, now);
            order = orderDAO.findById(order.getId());
            List<OrderItem> items = orderItemDAO.findByOrderId(order.getId());

            dbManager.commitTransaction();
            return new DeliveryCancelOrderResult(new DeliveryOrderView(order, items, null));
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
