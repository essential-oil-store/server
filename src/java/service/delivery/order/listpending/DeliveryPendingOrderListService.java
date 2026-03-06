package service.delivery.order.listpending;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderdelivery.OrderDeliveryDAO;
import dao.orderitem.OrderItemDAO;
import database.manager.DbManager;
import model.Order;
import model.OrderDelivery;
import model.OrderItem;
import service.delivery.order.view.DeliveryOrderView;

@RequestScoped
public class DeliveryPendingOrderListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    @Inject
    private OrderDeliveryDAO orderDeliveryDAO;

    public DeliveryPendingOrderListResult execute(DeliveryPendingOrderListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Order> orders = orderDAO.findWithFilters(
                null,
                Order.STATUS_PENDING,
                null,
                null,
                null,
                null,
                null,
                command.getOrderBy(),
                command.getSortDirection(),
                command.getLimit(),
                command.getOffset()
            );
            int total = orderDAO.countWithFilters(
                null,
                Order.STATUS_PENDING,
                null,
                null,
                null,
                null,
                null
            );

            List<Integer> orderIds = new ArrayList<>();
            for (Order order : orders) {
                orderIds.add(order.getId());
            }

            List<OrderItem> allItems = orderItemDAO.findByOrderIds(orderIds);
            Map<Integer, List<OrderItem>> itemsByOrderId = new HashMap<>();
            for (OrderItem item : allItems) {
                if (item.getOrder() == null) {
                    continue;
                }
                int orderId = item.getOrder().getId();
                itemsByOrderId.computeIfAbsent(orderId, ignored -> new ArrayList<>()).add(item);
            }

            List<OrderDelivery> currentDeliveries = orderDeliveryDAO.findCurrentByOrderIds(orderIds);
            Map<Integer, OrderDelivery> currentDeliveryByOrderId = new HashMap<>();
            for (OrderDelivery delivery : currentDeliveries) {
                if (delivery.getOrderId() == null || currentDeliveryByOrderId.containsKey(delivery.getOrderId())) {
                    continue;
                }
                currentDeliveryByOrderId.put(delivery.getOrderId(), delivery);
            }

            List<DeliveryOrderView> views = new ArrayList<>();
            for (Order order : orders) {
                List<OrderItem> items = itemsByOrderId.getOrDefault(order.getId(), new ArrayList<>());
                views.add(new DeliveryOrderView(order, items, currentDeliveryByOrderId.get(order.getId())));
            }

            dbManager.commitTransaction();
            return new DeliveryPendingOrderListResult(views, total, command.getLimit(), command.getOffset());
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
