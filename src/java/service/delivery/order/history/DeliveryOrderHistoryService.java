package service.delivery.order.history;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import dao.orderdelivery.OrderDeliveryDAO;
import database.manager.DbManager;
import model.Order;
import model.OrderDelivery;

@RequestScoped
public class DeliveryOrderHistoryService {
    @Inject
    private DbManager dbManager;

    @Inject
    private OrderDeliveryDAO orderDeliveryDAO;

    @Inject
    private OrderDAO orderDAO;

    public DeliveryOrderHistoryResult execute(DeliveryOrderHistoryCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<OrderDelivery> assignments = orderDeliveryDAO.findHistoryByDeliveryUserId(
                command.getDeliveryUserId(),
                command.getAssignmentStatus(),
                command.getOrderStatus(),
                command.getLimit(),
                command.getOffset()
            );

            int total = orderDeliveryDAO.countHistoryByDeliveryUserId(
                command.getDeliveryUserId(),
                command.getAssignmentStatus(),
                command.getOrderStatus()
            );

            List<DeliveryOrderHistoryView> records = new ArrayList<>();
            for (OrderDelivery assignment : assignments) {
                Order order = null;
                if (assignment.getOrderId() != null) {
                    order = orderDAO.findById(assignment.getOrderId());
                }
                records.add(new DeliveryOrderHistoryView(order, assignment));
            }

            dbManager.commitTransaction();
            return new DeliveryOrderHistoryResult(records, total, command.getLimit(), command.getOffset());
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
