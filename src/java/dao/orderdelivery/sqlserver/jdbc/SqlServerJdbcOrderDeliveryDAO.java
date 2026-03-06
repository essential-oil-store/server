package dao.orderdelivery.sqlserver.jdbc;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.orderdelivery.OrderDeliveryDAO;
import database.manager.DbManager;
import model.OrderDelivery;
import model.User;
import util.AppTimeUtil;

@ApplicationScoped
public class SqlServerJdbcOrderDeliveryDAO implements OrderDeliveryDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "order_deliveries";

    private SQLException wrapSchemaAwareException(String action, SQLException e) {
        String message = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
        if (message.contains("invalid object name")
            || message.contains("invalid column name")
            || message.contains(TABLE.toLowerCase())) {
            return new SQLException(
                "Delivery schema is missing or outdated. Please run database migration for order_deliveries. Root cause: "
                    + e.getMessage(),
                e
            );
        }
        return new SQLException(action + ": " + e.getMessage(), e);
    }

    @Override
    public OrderDelivery findCurrentByOrderId(int orderId) throws SQLException {
        String sql = "SELECT TOP (1) "
            + "od.id, od.order_id, od.delivery_user_id, od.status, od.note, od.assigned_at, od.released_at, od.created_at, od.updated_at, "
            + "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status "
            + "FROM " + TABLE + " od "
            + "LEFT JOIN users u ON od.delivery_user_id = u.id "
            + "WHERE od.order_id = ? AND od.status = ? AND od.released_at IS NULL "
            + "ORDER BY od.assigned_at DESC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, orderId);
            statement.setString(2, OrderDelivery.STATUS_SHIPPING);

            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapResultSet(rs);
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to find current delivery assignment by order id", e);
        }
    }

    @Override
    public OrderDelivery findCurrentByOrderIdAndDeliveryUserId(int orderId, int deliveryUserId) throws SQLException {
        String sql = "SELECT TOP (1) "
            + "od.id, od.order_id, od.delivery_user_id, od.status, od.note, od.assigned_at, od.released_at, od.created_at, od.updated_at, "
            + "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status "
            + "FROM " + TABLE + " od "
            + "LEFT JOIN users u ON od.delivery_user_id = u.id "
            + "WHERE od.order_id = ? AND od.delivery_user_id = ? AND od.status = ? AND od.released_at IS NULL "
            + "ORDER BY od.assigned_at DESC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, orderId);
            statement.setInt(2, deliveryUserId);
            statement.setString(3, OrderDelivery.STATUS_SHIPPING);

            try (ResultSet rs = statement.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return mapResultSet(rs);
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to find current delivery assignment by order id and delivery user id", e);
        }
    }

    @Override
    public List<OrderDelivery> findCurrentByOrderIds(List<Integer> orderIds) throws SQLException {
        if (orderIds == null || orderIds.isEmpty()) {
            return new ArrayList<>();
        }

        String placeholders = String.join(", ", Collections.nCopies(orderIds.size(), "?"));

        String sql = "SELECT "
            + "od.id, od.order_id, od.delivery_user_id, od.status, od.note, od.assigned_at, od.released_at, od.created_at, od.updated_at, "
            + "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status "
            + "FROM " + TABLE + " od "
            + "LEFT JOIN users u ON od.delivery_user_id = u.id "
            + "WHERE od.order_id IN (" + placeholders + ") AND od.status = ? AND od.released_at IS NULL "
            + "ORDER BY od.assigned_at DESC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            int index = 1;
            for (Integer orderId : orderIds) {
                statement.setInt(index++, orderId);
            }
            statement.setString(index, OrderDelivery.STATUS_SHIPPING);

            try (ResultSet rs = statement.executeQuery()) {
                List<OrderDelivery> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapResultSet(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to find current delivery assignments by order ids", e);
        }
    }

    @Override
    public List<OrderDelivery> findHistoryByOrderId(int orderId) throws SQLException {
        String sql = "SELECT "
            + "od.id, od.order_id, od.delivery_user_id, od.status, od.note, od.assigned_at, od.released_at, od.created_at, od.updated_at, "
            + "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status "
            + "FROM " + TABLE + " od "
            + "LEFT JOIN users u ON od.delivery_user_id = u.id "
            + "WHERE od.order_id = ? "
            + "ORDER BY od.assigned_at DESC, od.id DESC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, orderId);

            try (ResultSet rs = statement.executeQuery()) {
                List<OrderDelivery> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapResultSet(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to find delivery history by order id", e);
        }
    }

    @Override
    public List<OrderDelivery> findHistoryByDeliveryUserId(
        int deliveryUserId,
        String assignmentStatus,
        String orderStatus,
        int limit,
        int offset
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT "
            + "od.id, od.order_id, od.delivery_user_id, od.status, od.note, od.assigned_at, od.released_at, od.created_at, od.updated_at, "
            + "u.id AS u_id, u.email AS u_email, u.full_name AS u_full_name, u.avatar AS u_avatar, u.role AS u_role, u.status AS u_status "
            + "FROM " + TABLE + " od "
            + "LEFT JOIN users u ON od.delivery_user_id = u.id "
            + "JOIN orders o ON o.id = od.order_id "
            + "WHERE od.delivery_user_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(deliveryUserId);

        if (assignmentStatus != null && !assignmentStatus.trim().isEmpty()) {
            sql.append(" AND od.status = ?");
            params.add(assignmentStatus.trim().toLowerCase());
        }
        if (orderStatus != null && !orderStatus.trim().isEmpty()) {
            sql.append(" AND o.status = ?");
            params.add(orderStatus.trim().toLowerCase());
        }

        sql.append(" ORDER BY od.assigned_at DESC, od.id DESC ");
        sql.append(" OFFSET ? ROWS FETCH NEXT ? ROWS ONLY");
        params.add(offset);
        params.add(limit);

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object p = params.get(i);
                if (p instanceof Integer) {
                    statement.setInt(i + 1, (Integer) p);
                } else {
                    statement.setString(i + 1, String.valueOf(p));
                }
            }

            try (ResultSet rs = statement.executeQuery()) {
                List<OrderDelivery> result = new ArrayList<>();
                while (rs.next()) {
                    result.add(mapResultSet(rs));
                }
                return result;
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to find delivery history by delivery user id", e);
        }
    }

    @Override
    public int countHistoryByDeliveryUserId(int deliveryUserId, String assignmentStatus, String orderStatus)
        throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) AS total FROM " + TABLE + " od "
            + "JOIN orders o ON o.id = od.order_id "
            + "WHERE od.delivery_user_id = ?");
        List<Object> params = new ArrayList<>();
        params.add(deliveryUserId);

        if (assignmentStatus != null && !assignmentStatus.trim().isEmpty()) {
            sql.append(" AND od.status = ?");
            params.add(assignmentStatus.trim().toLowerCase());
        }
        if (orderStatus != null && !orderStatus.trim().isEmpty()) {
            sql.append(" AND o.status = ?");
            params.add(orderStatus.trim().toLowerCase());
        }

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object p = params.get(i);
                if (p instanceof Integer) {
                    statement.setInt(i + 1, (Integer) p);
                } else {
                    statement.setString(i + 1, String.valueOf(p));
                }
            }

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
                return 0;
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to count delivery history by delivery user id", e);
        }
    }

    @Override
    public List<Integer> findShippingOrderIdsByDeliveryUserId(int deliveryUserId, int limit, int offset) throws SQLException {
        String sql = "SELECT od.order_id "
            + "FROM " + TABLE + " od "
            + "JOIN orders o ON o.id = od.order_id "
            + "WHERE od.delivery_user_id = ? "
            + "AND od.status = ? "
            + "AND od.released_at IS NULL "
            + "AND o.status = ? "
            + "ORDER BY o.updated_at DESC, o.id DESC "
            + "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, deliveryUserId);
            statement.setString(2, OrderDelivery.STATUS_SHIPPING);
            statement.setString(3, "shipping");
            statement.setInt(4, offset);
            statement.setInt(5, limit);

            try (ResultSet rs = statement.executeQuery()) {
                List<Integer> orderIds = new ArrayList<>();
                while (rs.next()) {
                    orderIds.add(rs.getInt("order_id"));
                }
                return orderIds;
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to find shipping order ids by delivery user id", e);
        }
    }

    @Override
    public int countShippingOrdersByDeliveryUserId(int deliveryUserId) throws SQLException {
        String sql = "SELECT COUNT(*) AS total "
            + "FROM " + TABLE + " od "
            + "JOIN orders o ON o.id = od.order_id "
            + "WHERE od.delivery_user_id = ? "
            + "AND od.status = ? "
            + "AND od.released_at IS NULL "
            + "AND o.status = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, deliveryUserId);
            statement.setString(2, OrderDelivery.STATUS_SHIPPING);
            statement.setString(3, "shipping");

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
                return 0;
            }
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to count shipping orders by delivery user id", e);
        }
    }

    @Override
    public OrderDelivery create(OrderDelivery orderDelivery) throws SQLException {
        String sql = "INSERT INTO " + TABLE
            + " (order_id, delivery_user_id, status, note, assigned_at, released_at, created_at, updated_at) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            Instant now = AppTimeUtil.now();
            Instant assignedAt = orderDelivery.getAssignedAt() != null ? orderDelivery.getAssignedAt() : now;
            Instant createdAt = orderDelivery.getCreatedAt() != null ? orderDelivery.getCreatedAt() : now;
            Instant updatedAt = orderDelivery.getUpdatedAt() != null ? orderDelivery.getUpdatedAt() : now;

            statement.setInt(1, orderDelivery.getOrderId());
            statement.setInt(2, orderDelivery.getDeliveryUser().getId());
            statement.setString(3, orderDelivery.getStatus());
            statement.setString(4, orderDelivery.getNote());
            statement.setTimestamp(5, Timestamp.from(assignedAt));
            if (orderDelivery.getReleasedAt() != null) {
                statement.setTimestamp(6, Timestamp.from(orderDelivery.getReleasedAt()));
            } else {
                statement.setTimestamp(6, null);
            }
            statement.setTimestamp(7, Timestamp.from(createdAt));
            statement.setTimestamp(8, Timestamp.from(updatedAt));

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    orderDelivery.setId(rs.getInt(1));
                }
            }

            return orderDelivery;
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to create order delivery assignment", e);
        }
    }

    @Override
    public OrderDelivery update(OrderDelivery orderDelivery) throws SQLException {
        String sql = "UPDATE " + TABLE
            + " SET status = ?, note = ?, assigned_at = ?, released_at = ?, updated_at = ? "
            + "WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            Instant updatedAt = orderDelivery.getUpdatedAt() != null ? orderDelivery.getUpdatedAt() : AppTimeUtil.now();
            Instant assignedAt = orderDelivery.getAssignedAt() != null ? orderDelivery.getAssignedAt() : updatedAt;

            statement.setString(1, orderDelivery.getStatus());
            statement.setString(2, orderDelivery.getNote());
            statement.setTimestamp(3, Timestamp.from(assignedAt));
            if (orderDelivery.getReleasedAt() != null) {
                statement.setTimestamp(4, Timestamp.from(orderDelivery.getReleasedAt()));
            } else {
                statement.setTimestamp(4, null);
            }
            statement.setTimestamp(5, Timestamp.from(updatedAt));
            statement.setInt(6, orderDelivery.getId());

            statement.executeUpdate();
            return orderDelivery;
        } catch (SQLException e) {
            throw wrapSchemaAwareException("Failed to update order delivery assignment", e);
        }
    }

    private OrderDelivery mapResultSet(ResultSet rs) throws SQLException {
        Timestamp assignedTs = rs.getTimestamp("assigned_at");
        Timestamp releasedTs = rs.getTimestamp("released_at");
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        User user = null;
        int userId = rs.getInt("u_id");
        if (!rs.wasNull() && userId > 0) {
            user = new User();
            user.setId(userId);
            user.setEmail(rs.getString("u_email"));
            user.setFullName(rs.getString("u_full_name"));
            user.setAvatar(rs.getString("u_avatar"));
            user.setRole(rs.getString("u_role"));
            user.setStatus(rs.getString("u_status"));
        }

        Integer orderId = rs.getInt("order_id");
        if (rs.wasNull()) {
            orderId = null;
        }

        return new OrderDelivery(
            rs.getInt("id"),
            orderId,
            user,
            rs.getString("status"),
            rs.getString("note"),
            assignedTs != null ? assignedTs.toInstant() : null,
            releasedTs != null ? releasedTs.toInstant() : null,
            createdTs != null ? createdTs.toInstant() : null,
            updatedTs != null ? updatedTs.toInstant() : null
        );
    }
}
