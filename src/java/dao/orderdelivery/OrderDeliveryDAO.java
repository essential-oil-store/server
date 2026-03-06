package dao.orderdelivery;

import java.sql.SQLException;
import java.util.List;

import model.OrderDelivery;

public interface OrderDeliveryDAO {
    public OrderDelivery findCurrentByOrderId(int orderId) throws SQLException;
    public OrderDelivery findCurrentByOrderIdAndDeliveryUserId(int orderId, int deliveryUserId) throws SQLException;
    public List<OrderDelivery> findCurrentByOrderIds(List<Integer> orderIds) throws SQLException;
    public List<OrderDelivery> findHistoryByOrderId(int orderId) throws SQLException;
    public List<OrderDelivery> findHistoryByDeliveryUserId(
        int deliveryUserId,
        String assignmentStatus,
        String orderStatus,
        int limit,
        int offset
    ) throws SQLException;
    public int countHistoryByDeliveryUserId(
        int deliveryUserId,
        String assignmentStatus,
        String orderStatus
    ) throws SQLException;
    public List<Integer> findShippingOrderIdsByDeliveryUserId(int deliveryUserId, int limit, int offset) throws SQLException;
    public int countShippingOrdersByDeliveryUserId(int deliveryUserId) throws SQLException;
    public OrderDelivery create(OrderDelivery orderDelivery) throws SQLException;
    public OrderDelivery update(OrderDelivery orderDelivery) throws SQLException;
}
