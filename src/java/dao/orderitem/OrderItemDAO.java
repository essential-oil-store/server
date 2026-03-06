package dao.orderitem;

import java.sql.SQLException;
import java.util.List;

import model.OrderItem;

public interface OrderItemDAO {
    OrderItem findById(int id) throws SQLException;
    List<OrderItem> findByOrderId(int orderId) throws SQLException;
    List<OrderItem> findByOrderIds(List<Integer> orderIds) throws SQLException;
    OrderItem create(OrderItem orderItem) throws SQLException;
    void delete(int id) throws SQLException;
    void deleteByOrderId(int orderId) throws SQLException;
}
