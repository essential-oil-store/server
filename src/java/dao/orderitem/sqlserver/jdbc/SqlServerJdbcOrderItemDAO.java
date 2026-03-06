package dao.orderitem.sqlserver.jdbc;

import java.sql.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.orderitem.OrderItemDAO;
import database.manager.DbManager;
import model.Order;
import model.OrderItem;
import model.Product;
import model.Category;
import util.AppTimeUtil;

@ApplicationScoped
public class SqlServerJdbcOrderItemDAO implements OrderItemDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "order_items";

    @Override
    public OrderItem findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) " +
                     "oi.id, oi.order_id, oi.product_id, oi.quantity, oi.price, oi.created_at, oi.updated_at, " +
                     "p.id AS p_id, p.name AS p_name, p.short_description AS p_short_description, p.description AS p_description, p.price AS p_price, " +
                     "p.original_price AS p_original_price, p.image AS p_image, p.status AS p_status, " +
                     "p.stock AS p_stock, p.category_id AS p_category_id, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " oi " +
                     "LEFT JOIN products p ON oi.product_id = p.id " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE oi.id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToOrderItem(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public List<OrderItem> findByOrderId(int orderId) throws SQLException {
        String sql = "SELECT " +
                     "oi.id, oi.order_id, oi.product_id, oi.quantity, oi.price, oi.created_at, oi.updated_at, " +
                     "p.id AS p_id, p.name AS p_name, p.short_description AS p_short_description, p.description AS p_description, p.price AS p_price, " +
                     "p.original_price AS p_original_price, p.image AS p_image, p.status AS p_status, " +
                     "p.stock AS p_stock, p.category_id AS p_category_id, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " oi " +
                     "LEFT JOIN products p ON oi.product_id = p.id " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE oi.order_id = ? " +
                     "ORDER BY oi.id";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, orderId);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<OrderItem> orderItems = new ArrayList<>();
                while (resultSet.next()) {
                    try {
                        orderItems.add(mapResultSetToOrderItem(resultSet));
                    } catch (SQLException e) {
                        // Log error but continue processing other items
                        continue;
                    }
                }
                return orderItems;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by order_id", TABLE), e);
        }
    }

    @Override
    public List<OrderItem> findByOrderIds(List<Integer> orderIds) throws SQLException {
        if (orderIds == null || orderIds.isEmpty()) {
            return new ArrayList<>();
        }

        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < orderIds.size(); i++) {
            if (i > 0) placeholders.append(", ");
            placeholders.append("?");
        }

        String sql = "SELECT " +
                     "oi.id, oi.order_id, oi.product_id, oi.quantity, oi.price, oi.created_at, oi.updated_at, " +
                     "p.id AS p_id, p.name AS p_name, p.short_description AS p_short_description, p.description AS p_description, p.price AS p_price, " +
                     "p.original_price AS p_original_price, p.image AS p_image, p.status AS p_status, " +
                     "p.stock AS p_stock, p.category_id AS p_category_id, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " oi " +
                     "LEFT JOIN products p ON oi.product_id = p.id " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE oi.order_id IN (" + placeholders + ") " +
                     "ORDER BY oi.order_id, oi.id";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            for (int i = 0; i < orderIds.size(); i++) {
                statement.setInt(i + 1, orderIds.get(i));
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<OrderItem> orderItems = new ArrayList<>();
                while (resultSet.next()) {
                    orderItems.add(mapResultSetToOrderItem(resultSet));
                }
                return orderItems;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by order_ids", TABLE), e);
        }
    }

    @Override
    public OrderItem create(OrderItem orderItem) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (order_id, product_id, quantity, price, created_at, updated_at) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            Instant createdAt = orderItem.getCreatedAt() != null ? orderItem.getCreatedAt() : AppTimeUtil.now();
            Instant updatedAt = orderItem.getUpdatedAt() != null ? orderItem.getUpdatedAt() : createdAt;

            statement.setInt(1, orderItem.getOrder().getId());
            statement.setInt(2, orderItem.getProduct().getId());
            statement.setInt(3, orderItem.getQuantity());
            statement.setBigDecimal(4, orderItem.getPrice());
            statement.setTimestamp(5, Timestamp.from(createdAt));
            statement.setTimestamp(6, Timestamp.from(updatedAt));

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    orderItem.setId(rs.getInt(1));
                }
            }

            // Fetch the created order item with timestamps
            return findById(orderItem.getId());

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to create %s", TABLE), e);
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public void deleteByOrderId(int orderId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE order_id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, orderId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by order_id %d", TABLE, orderId), e);
        }
    }

    private OrderItem mapResultSetToOrderItem(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        // Load order (minimal info, just ID)
        Order order = null;
        int orderId = rs.getInt("order_id");
        if (!rs.wasNull() && orderId > 0) {
            order = new Order();
            order.setId(orderId);
        }

        // Load product from joined result set (avoid N+1 query)
        Product product = null;
        int productId = rs.getInt("product_id");
        if (!rs.wasNull() && productId > 0) {
            int joinedProductId = rs.getInt("p_id");
            if (!rs.wasNull() && joinedProductId > 0) {
                product = new Product();
                product.setId(joinedProductId);
                product.setName(rs.getString("p_name"));
                product.setShortDescription(rs.getString("p_short_description"));
                product.setDescription(rs.getString("p_description"));
                
                BigDecimal productPrice = rs.getBigDecimal("p_price");
                if (rs.wasNull()) {
                    productPrice = BigDecimal.ZERO;
                }
                product.setPrice(productPrice);
                
                BigDecimal originalPrice = rs.getBigDecimal("p_original_price");
                if (!rs.wasNull()) {
                    product.setOriginalPrice(originalPrice);
                }
                
                product.setImage(rs.getString("p_image"));
                product.setStatus(rs.getString("p_status"));
                
                int stock = rs.getInt("p_stock");
                if (rs.wasNull()) {
                    stock = 0;
                }
                product.setStock(stock);

                // Load category from joined result set
                Category category = null;
                int categoryId = rs.getInt("p_category_id");
                if (!rs.wasNull() && categoryId > 0) {
                    int joinedCategoryId = rs.getInt("cat_id");
                    if (!rs.wasNull() && joinedCategoryId > 0) {
                        category = new Category();
                        category.setId(joinedCategoryId);
                        category.setName(rs.getString("category_name"));
                        category.setDescription(rs.getString("category_description"));
                        category.setImage(rs.getString("category_image"));
                        category.setStatus(rs.getString("category_status"));
                        // Note: parent category is not loaded to avoid recursion
                    }
                }
                product.setCategory(category);
            }
        }

        BigDecimal price = rs.getBigDecimal("price");
        if (rs.wasNull()) {
            price = BigDecimal.ZERO;
        }

        return new OrderItem(
                rs.getInt("id"),
                order,
                product,
                rs.getInt("quantity"),
                price,
                createdAt,
                updatedAt
        );
    }
}
