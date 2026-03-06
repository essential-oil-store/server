package dao.order.sqlserver.jdbc;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.order.OrderDAO;
import database.manager.DbManager;
import model.Order;
import model.User;
import util.AppTimeUtil;

@ApplicationScoped
public class SqlServerJdbcOrderDAO implements OrderDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "orders";

    @Override
    public Order findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) " +
                     "o.id, o.user_id, o.status, o.total, o.shipping_address, " +
                     "o.shipping_phone, o.shipping_name, o.notes, o.created_at, o.updated_at, " +
                     "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, " +
                     "u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status " +
                     "FROM " + TABLE + " o " +
                     "LEFT JOIN users u ON o.user_id = u.id " +
                     "WHERE o.id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToOrder(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public List<Order> findByUserId(int userId) throws SQLException {
        String sql = "SELECT " +
                     "o.id, o.user_id, o.status, o.total, o.shipping_address, " +
                     "o.shipping_phone, o.shipping_name, o.notes, o.created_at, o.updated_at, " +
                     "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, " +
                     "u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status " +
                     "FROM " + TABLE + " o " +
                     "LEFT JOIN users u ON o.user_id = u.id " +
                     "WHERE o.user_id = ? " +
                     "ORDER BY o.created_at DESC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Order> orders = new ArrayList<>();
                while (resultSet.next()) {
                    orders.add(mapResultSetToOrder(resultSet));
                }
                return orders;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by user_id", TABLE), e);
        }
    }

    @Override
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM " + TABLE;

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }
            return 0;
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s", TABLE), e);
        }
    }

    @Override
    public int countByStatus(String status) throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM " + TABLE + " WHERE status = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, status);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s by status %s", TABLE, status), e);
        }
    }

    @Override
    public int countByStatusAndDateRange(String status, Instant startDate, Instant endDate) throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM " + TABLE + " WHERE status = ? AND created_at >= ? AND created_at < ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setTimestamp(2, Timestamp.from(startDate));
            statement.setTimestamp(3, Timestamp.from(endDate));

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s by status %s and date range", TABLE, status), e);
        }
    }

    @Override
    public int countByDateRange(Instant startDate, Instant endDate) throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM " + TABLE + " WHERE created_at >= ? AND created_at < ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setTimestamp(1, Timestamp.from(startDate));
            statement.setTimestamp(2, Timestamp.from(endDate));

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s by date range", TABLE), e);
        }
    }

    @Override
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
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT " +
                     "o.id, o.user_id, o.status, o.total, o.shipping_address, " +
                     "o.shipping_phone, o.shipping_name, o.notes, o.created_at, o.updated_at, " +
                     "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, " +
                     "u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status " +
                     "FROM " + TABLE + " o " +
                     "LEFT JOIN users u ON o.user_id = u.id " +
                     "WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (userId != null && userId > 0) {
            sql.append(" AND o.user_id = ?");
            params.add(userId);
        }
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND o.status = ?");
            params.add(status.trim().toLowerCase());
        }
        if (createdFrom != null) {
            sql.append(" AND o.created_at >= ?");
            params.add(Timestamp.from(createdFrom));
        }
        if (createdTo != null) {
            sql.append(" AND o.created_at <= ?");
            params.add(Timestamp.from(createdTo));
        }
        if (minTotal != null) {
            sql.append(" AND o.total >= ?");
            params.add(minTotal);
        }
        if (maxTotal != null) {
            sql.append(" AND o.total <= ?");
            params.add(maxTotal);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (o.shipping_name LIKE ? OR o.shipping_phone LIKE ? OR o.shipping_address LIKE ? OR o.notes LIKE ?)");
            String likeValue = "%" + keyword.trim() + "%";
            params.add(likeValue);
            params.add(likeValue);
            params.add(likeValue);
            params.add(likeValue);
        }

        String validOrderBy = validateOrderBy(orderBy);
        String validSortDirection = (sortDirection != null && sortDirection.equalsIgnoreCase("ASC")) ? "ASC" : "DESC";
        sql.append(" ORDER BY o.").append(validOrderBy).append(" ").append(validSortDirection);
        sql.append(" OFFSET ? ROWS FETCH NEXT ? ROWS ONLY");
        params.add(offset);
        params.add(limit);

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Timestamp) {
                    statement.setTimestamp(i + 1, (Timestamp) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                } else {
                    statement.setObject(i + 1, param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Order> orders = new ArrayList<>();
                while (resultSet.next()) {
                    orders.add(mapResultSetToOrder(resultSet));
                }
                return orders;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s with filters", TABLE), e);
        }
    }

    @Override
    public int countWithFilters(
        Integer userId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minTotal,
        BigDecimal maxTotal,
        String keyword
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) AS total FROM " + TABLE + " o WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (userId != null && userId > 0) {
            sql.append(" AND o.user_id = ?");
            params.add(userId);
        }
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND o.status = ?");
            params.add(status.trim().toLowerCase());
        }
        if (createdFrom != null) {
            sql.append(" AND o.created_at >= ?");
            params.add(Timestamp.from(createdFrom));
        }
        if (createdTo != null) {
            sql.append(" AND o.created_at <= ?");
            params.add(Timestamp.from(createdTo));
        }
        if (minTotal != null) {
            sql.append(" AND o.total >= ?");
            params.add(minTotal);
        }
        if (maxTotal != null) {
            sql.append(" AND o.total <= ?");
            params.add(maxTotal);
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (o.shipping_name LIKE ? OR o.shipping_phone LIKE ? OR o.shipping_address LIKE ? OR o.notes LIKE ?)");
            String likeValue = "%" + keyword.trim() + "%";
            params.add(likeValue);
            params.add(likeValue);
            params.add(likeValue);
            params.add(likeValue);
        }

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Timestamp) {
                    statement.setTimestamp(i + 1, (Timestamp) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                } else {
                    statement.setObject(i + 1, param);
                }
            }

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s with filters", TABLE), e);
        }
    }

    @Override
    public BigDecimal sumTotalByStatus(String status) throws SQLException {
        String sql = "SELECT SUM(total) AS revenue FROM " + TABLE + " WHERE status = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, status);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    BigDecimal revenue = rs.getBigDecimal("revenue");
                    return revenue != null ? revenue : BigDecimal.ZERO;
                }
                return BigDecimal.ZERO;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to sum total for %s by status %s", TABLE, status), e);
        }
    }

    @Override
    public BigDecimal sumTotalByStatusAndDateRange(String status, Instant startDate, Instant endDate) throws SQLException {
        String sql = "SELECT SUM(total) AS revenue FROM " + TABLE + " WHERE status = ? AND created_at >= ? AND created_at < ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, status);
            statement.setTimestamp(2, Timestamp.from(startDate));
            statement.setTimestamp(3, Timestamp.from(endDate));

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    BigDecimal revenue = rs.getBigDecimal("revenue");
                    return revenue != null ? revenue : BigDecimal.ZERO;
                }
                return BigDecimal.ZERO;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to sum total for %s by status %s and date range", TABLE, status), e);
        }
    }

    @Override
    public BigDecimal sumTotalByDateRange(Instant startDate, Instant endDate) throws SQLException {
        String sql = "SELECT SUM(total) AS revenue FROM " + TABLE + " WHERE created_at >= ? AND created_at < ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setTimestamp(1, Timestamp.from(startDate));
            statement.setTimestamp(2, Timestamp.from(endDate));

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    BigDecimal revenue = rs.getBigDecimal("revenue");
                    return revenue != null ? revenue : BigDecimal.ZERO;
                }
                return BigDecimal.ZERO;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to sum total for %s by date range", TABLE), e);
        }
    }

    @Override
    public Order create(Order order) throws SQLException {
        String sql = "INSERT INTO " + TABLE + 
                     " (user_id, status, total, shipping_address, shipping_phone, shipping_name, notes, created_at, updated_at) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            Instant createdAt = order.getCreatedAt() != null ? order.getCreatedAt() : AppTimeUtil.now();
            Instant updatedAt = order.getUpdatedAt() != null ? order.getUpdatedAt() : createdAt;

            statement.setInt(1, order.getUser().getId());
            statement.setString(2, order.getStatus());
            statement.setBigDecimal(3, order.getTotal());
            statement.setString(4, order.getShippingAddress());
            statement.setString(5, order.getShippingPhone());
            statement.setString(6, order.getShippingName());
            statement.setString(7, order.getNotes());
            statement.setTimestamp(8, Timestamp.from(createdAt));
            statement.setTimestamp(9, Timestamp.from(updatedAt));

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) order.setId(rs.getInt(1));
            }

            return order;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to create %s", TABLE), e);
        }
    }

    @Override
    public Order update(Order order) throws SQLException {
        String sql = "UPDATE " + TABLE + 
                     " SET status = ?, total = ?, shipping_address = ?, shipping_phone = ?, " +
                     "shipping_name = ?, notes = ?, updated_at = ? " +
                     "WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            Instant updatedAt = order.getUpdatedAt() != null ? order.getUpdatedAt() : AppTimeUtil.now();

            statement.setString(1, order.getStatus());
            statement.setBigDecimal(2, order.getTotal());
            statement.setString(3, order.getShippingAddress());
            statement.setString(4, order.getShippingPhone());
            statement.setString(5, order.getShippingName());
            statement.setString(6, order.getNotes());
            statement.setTimestamp(7, Timestamp.from(updatedAt));
            statement.setInt(8, order.getId());

            statement.executeUpdate();
            return order;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to update %s by id %d", TABLE, order.getId()), e);
        }
    }

    @Override
    public void updateStatusById(int orderId, String status, Instant updatedAt) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET status = ?, updated_at = ? WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            Instant effectiveUpdatedAt = updatedAt != null ? updatedAt : AppTimeUtil.now();
            statement.setString(1, status);
            statement.setTimestamp(2, Timestamp.from(effectiveUpdatedAt));
            statement.setInt(3, orderId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to update status for %s by id %d", TABLE, orderId), e);
        }
    }

    @Override
    public int deleteByIds(List<Integer> orderIds) throws SQLException {
        if (orderIds == null || orderIds.isEmpty()) {
            return 0;
        }

        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < orderIds.size(); i++) {
            if (i > 0) placeholders.append(", ");
            placeholders.append("?");
        }

        String sql = "DELETE FROM " + TABLE + " WHERE id IN (" + placeholders + ")";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            for (int i = 0; i < orderIds.size(); i++) {
                statement.setInt(i + 1, orderIds.get(i));
            }
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by ids", TABLE), e);
        }
    }

    private Order mapResultSetToOrder(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        User user = null;
        int joinedUserId = rs.getInt("u_id");
        if (!rs.wasNull() && joinedUserId > 0) {
            user = new User();
            user.setId(joinedUserId);
            user.setEmail(rs.getString("u_email"));
            user.setFullName(rs.getString("u_full_name"));
            user.setAvatar(rs.getString("u_avatar"));
            user.setRole(rs.getString("u_role"));
            user.setStatus(rs.getString("u_status"));
        }

        return new Order(
                rs.getInt("id"),
                user,
                rs.getString("status"),
                rs.getBigDecimal("total"),
                rs.getString("shipping_address"),
                rs.getString("shipping_phone"),
                rs.getString("shipping_name"),
                rs.getString("notes"),
                createdAt,
                updatedAt
        );
    }

    private String validateOrderBy(String orderBy) {
        if (orderBy == null || orderBy.trim().isEmpty()) return "created_at";
        String orderByTrimmed = orderBy.trim().toLowerCase();
        switch (orderByTrimmed) {
            case "id":
            case "created_at":
            case "updated_at":
            case "total":
            case "status":
                return orderByTrimmed;
            default:
                return "created_at";
        }
    }
}
