package service.admin.order.list;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderitem.OrderItemDAO;
import database.manager.DbManager;
import model.Order;
import model.OrderItem;
import service.admin.order.view.AdminOrderView;

@RequestScoped
public class AdminOrderListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDAO orderDAO;

    @Inject
    private OrderItemDAO orderItemDAO;

    public AdminOrderListResult execute(AdminOrderListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Order> orders = orderDAO.findWithFilters(
                command.getUserId(),
                command.getStatus(),
                command.getCreatedFrom(),
                command.getCreatedTo(),
                command.getMinTotal(),
                command.getMaxTotal(),
                command.getKeyword(),
                command.getOrderBy(),
                command.getSortDirection(),
                command.getLimit(),
                command.getOffset()
            );
            int total = orderDAO.countWithFilters(
                command.getUserId(),
                command.getStatus(),
                command.getCreatedFrom(),
                command.getCreatedTo(),
                command.getMinTotal(),
                command.getMaxTotal(),
                command.getKeyword()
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

            List<AdminOrderView> orderViews = new ArrayList<>();
            for (Order order : orders) {
                List<OrderItem> items = itemsByOrderId.getOrDefault(order.getId(), new ArrayList<>());
                orderViews.add(new AdminOrderView(order, items));
            }

            dbManager.commitTransaction();
            return new AdminOrderListResult(orderViews, total, command.getLimit(), command.getOffset());
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
