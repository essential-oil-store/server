package dao.wishlist.sqlserver.jdbc;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.wishlist.WishlistDAO;
import database.manager.DbManager;
import model.Category;
import model.WishlistItem;
import model.Product;
import model.User;

@ApplicationScoped
public class SqlServerJdbcWishlistDAO implements WishlistDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "wishlist_items";

    @Override
    public WishlistItem findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) " +
                     "wi.id, wi.user_id, wi.product_id, wi.created_at, wi.updated_at, " +
                     "p.id AS p_id, p.name AS p_name, p.short_description AS p_short_description, p.description AS p_description, p.price AS p_price, " +
                     "p.original_price AS p_original_price, p.image AS p_image, p.status AS p_status, " +
                     "p.stock AS p_stock, p.sold_count AS p_sold_count, p.category_id AS p_category_id, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " wi " +
                     "LEFT JOIN products p ON wi.product_id = p.id " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE wi.id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToWishlistItem(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public WishlistItem findByUserAndProduct(int userId, int productId) throws SQLException {
        String sql = "SELECT TOP (1) " +
                     "wi.id, wi.user_id, wi.product_id, wi.created_at, wi.updated_at, " +
                     "p.id AS p_id, p.name AS p_name, p.short_description AS p_short_description, p.description AS p_description, p.price AS p_price, " +
                     "p.original_price AS p_original_price, p.image AS p_image, p.status AS p_status, " +
                     "p.stock AS p_stock, p.sold_count AS p_sold_count, p.category_id AS p_category_id, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " wi " +
                     "LEFT JOIN products p ON wi.product_id = p.id " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE wi.user_id = ? AND wi.product_id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, productId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToWishlistItem(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by user_id and product_id", TABLE), e);
        }
    }

    @Override
    public List<WishlistItem> findByUserId(int userId) throws SQLException {
        String sql = "SELECT " +
                     "wi.id, wi.user_id, wi.product_id, wi.created_at, wi.updated_at, " +
                     "p.id AS p_id, p.name AS p_name, p.short_description AS p_short_description, p.description AS p_description, p.price AS p_price, " +
                     "p.original_price AS p_original_price, p.image AS p_image, p.status AS p_status, " +
                     "p.stock AS p_stock, p.sold_count AS p_sold_count, p.category_id AS p_category_id, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " wi " +
                     "LEFT JOIN products p ON wi.product_id = p.id " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE wi.user_id = ? " +
                     "ORDER BY wi.created_at DESC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<WishlistItem> wishlistItems = new ArrayList<>();
                while (resultSet.next()) {
                    wishlistItems.add(mapResultSetToWishlistItem(resultSet));
                }
                return wishlistItems;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by user_id", TABLE), e);
        }
    }

    @Override
    public WishlistItem create(WishlistItem wishlistItem) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (user_id, product_id) " +
                     "VALUES (?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, wishlistItem.getUser().getId());
            statement.setInt(2, wishlistItem.getProduct().getId());

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) wishlistItem.setId(rs.getInt(1));
            }

            return wishlistItem;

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
    public void deleteByUserAndProduct(int userId, int productId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE user_id = ? AND product_id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, productId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by user_id and product_id", TABLE), e);
        }
    }

    @Override
    public void deleteByUserId(int userId) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE user_id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by user_id %d", TABLE, userId), e);
        }
    }

    @Override
    public int countByUserId(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + TABLE + " WHERE user_id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s by user_id", TABLE), e);
        }
    }

    @Override
    public boolean exists(int userId, int productId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + TABLE + " WHERE user_id = ? AND product_id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setInt(2, productId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
                return false;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to check existence in %s", TABLE), e);
        }
    }

    private WishlistItem mapResultSetToWishlistItem(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        User user = null;
        int userId = rs.getInt("user_id");
        if (!rs.wasNull() && userId > 0) {
            user = new User();
            user.setId(userId);
        }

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
                product.setPrice(rs.getBigDecimal("p_price"));
                product.setOriginalPrice(rs.getBigDecimal("p_original_price"));
                product.setImage(rs.getString("p_image"));
                product.setStatus(rs.getString("p_status"));
                product.setStock(rs.getInt("p_stock"));
                product.setSoldCount(rs.getInt("p_sold_count"));

                int categoryId = rs.getInt("p_category_id");
                if (!rs.wasNull() && categoryId > 0) {
                    Category category = new Category();
                    int joinedCategoryId = rs.getInt("cat_id");
                    category.setId(!rs.wasNull() && joinedCategoryId > 0 ? joinedCategoryId : categoryId);
                    category.setName(rs.getString("category_name"));
                    category.setDescription(rs.getString("category_description"));
                    category.setImage(rs.getString("category_image"));
                    category.setStatus(rs.getString("category_status"));

                    int parentId = rs.getInt("category_parent_id");
                    if (!rs.wasNull() && parentId > 0) {
                        Category parent = new Category();
                        parent.setId(parentId);
                        category.setParent(parent);
                    }
                    product.setCategory(category);
                }
            }
        }

        return new WishlistItem(
                rs.getInt("id"),
                user,
                product,
                createdAt,
                updatedAt
        );
    }
}
