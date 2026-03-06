package service.delivery.order.receive;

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
public class DeliveryReceiveOrderService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    @Inject
    private OrderDeliveryDAO orderDeliveryDAO;

    public DeliveryReceiveOrderResult execute(DeliveryReceiveOrderCommand command, User deliveryUser)
        throws SQLException {
        try {
            dbManager.beginTransaction();

            Order order = orderDAO.findById(command.getOrderId());
            if (order == null) {
                throw new BusinessException("Order not found");
            }
            if (!Order.STATUS_PENDING.equals(order.getStatus())) {
                throw new BusinessException("Only pending orders can be received");
            }

            OrderDelivery currentDelivery = orderDeliveryDAO.findCurrentByOrderId(order.getId());
            if (currentDelivery != null) {
                throw new BusinessException("Order is already assigned to another delivery user");
            }

            Instant now = AppTimeUtil.now();
            OrderDelivery assignment = new OrderDelivery();
            assignment.setOrderId(order.getId());
            assignment.setDeliveryUser(deliveryUser);
            assignment.setStatus(OrderDelivery.STATUS_SHIPPING);
            assignment.setAssignedAt(now);
            assignment.setCreatedAt(now);
            assignment.setUpdatedAt(now);
            assignment.setNote("Order received by delivery user");
            orderDeliveryDAO.create(assignment);

            // keep order status in sync in application layer (no DB trigger)
            orderDAO.updateStatusById(order.getId(), Order.STATUS_SHIPPING, now);
            order = orderDAO.findById(order.getId());
            List<OrderItem> items = orderItemDAO.findByOrderId(order.getId());

            dbManager.commitTransaction();
            return new DeliveryReceiveOrderResult(new DeliveryOrderView(order, items, assignment));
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
