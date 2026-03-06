package dao.order;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

import model.Order;

public interface OrderDAO {
    public Order findById(int id) throws SQLException;
    public List<Order> findByUserId(int userId) throws SQLException;
    public int countAll() throws SQLException;
    public int countByStatus(String status) throws SQLException;
    public int countByStatusAndDateRange(String status, Instant startDate, Instant endDate) throws SQLException;
    public int countByDateRange(Instant startDate, Instant endDate) throws SQLException;
    public List<Order> findWithFilters(
        Integer userId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minTotal,
        BigDecimal maxTotal,
        String keyword,
        String orderBy,
        String sortDirection,
        int limit,
        int offset
    ) throws SQLException;
    public int countWithFilters(
        Integer userId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minTotal,
        BigDecimal maxTotal,
        String keyword
    ) throws SQLException;
    public BigDecimal sumTotalByStatus(String status) throws SQLException;
    public BigDecimal sumTotalByStatusAndDateRange(String status, Instant startDate, Instant endDate) throws SQLException;
    public BigDecimal sumTotalByDateRange(Instant startDate, Instant endDate) throws SQLException;
    public Order create(Order order) throws SQLException;
    public Order update(Order order) throws SQLException;
    public void updateStatusById(int orderId, String status, Instant updatedAt) throws SQLException;
    public int deleteByIds(List<Integer> orderIds) throws SQLException;
}
