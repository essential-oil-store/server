package dao.product.sqlserver.jdbc;

import java.math.BigDecimal;
import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.product.ProductDAO;
import database.manager.DbManager;
import model.Category;
import model.Product;

@ApplicationScoped
public class SqlServerJdbcProductDAO implements ProductDAO {
    @Inject
    private DbManager dbManager;


    private static final String TABLE = "products";

    @Override
    public Product findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) " +
                     "p.id, p.name, p.short_description, p.description, p.price, p.original_price, p.image, " +
                     "p.category_id, p.status, p.stock, p.sold_count, p.created_at, p.updated_at, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " p " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE p.id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToProduct(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public List<Product> findAll() throws SQLException {
        String sql = "SELECT " +
                     "p.id, p.name, p.short_description, p.description, p.price, p.original_price, p.image, " +
                     "p.category_id, p.status, p.stock, p.sold_count, p.created_at, p.updated_at, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " p " +
                     "LEFT JOIN categories c ON p.category_id = c.id";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<Product> products = new ArrayList<>();
            while (resultSet.next()) {
                products.add(mapResultSetToProduct(resultSet));
            }
            return products;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find all %s", TABLE), e);
        }
    }

    @Override
    public List<Product> findWithPagination(int limit, int offset) throws SQLException {
        String sql = "SELECT " +
                     "p.id, p.name, p.short_description, p.description, p.price, p.original_price, p.image, " +
                     "p.category_id, p.status, p.stock, p.sold_count, p.created_at, p.updated_at, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " p " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "ORDER BY p.id OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, offset);
            statement.setInt(2, limit);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Product> products = new ArrayList<>();
                while (resultSet.next()) {
                    products.add(mapResultSetToProduct(resultSet));
                }
                return products;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s with pagination", TABLE), e);
        }
    }

    @Override
    public List<Product> findWithFilters(String search, Integer categoryId, String status, BigDecimal minPrice, BigDecimal maxPrice, String orderBy, String sortDirection, int limit, int offset) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT " +
                     "p.id, p.name, p.short_description, p.description, p.price, p.original_price, p.image, " +
                     "p.category_id, p.status, p.stock, p.sold_count, p.created_at, p.updated_at, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " p " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE 1=1");
        List<Object> params = new ArrayList<>();

        // Add search filter
        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (p.name LIKE ? OR p.short_description LIKE ? OR p.description LIKE ?)");
            String searchPattern = "%" + search.trim() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        // Add category filter
        if (categoryId != null && categoryId > 0) {
            sql.append(" AND p.category_id = ?");
            params.add(categoryId);
        }

        // Add status filter
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND p.status = ?");
            params.add(status.trim());
        }

        // Add price range filter
        if (minPrice != null) {
            sql.append(" AND p.price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND p.price <= ?");
            params.add(maxPrice);
        }

        // Add order by (prefix with p. for product table)
        String validOrderBy = validateOrderBy(orderBy);
        String validSortDirection = (sortDirection != null && sortDirection.equalsIgnoreCase("DESC")) ? "DESC" : "ASC";
        sql.append(" ORDER BY p.").append(validOrderBy).append(" ").append(validSortDirection);

        // Add pagination
        sql.append(" OFFSET ? ROWS FETCH NEXT ? ROWS ONLY");
        params.add(offset);
        params.add(limit);

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Product> products = new ArrayList<>();
                while (resultSet.next()) {
                    products.add(mapResultSetToProduct(resultSet));
                }
                return products;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s with filters", TABLE), e);
        }
    }

    @Override
    public List<Product> findWithAdminFilters(
        String search,
        Integer categoryId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String orderBy,
        String sortDirection,
        int limit,
        int offset
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT " +
                     "p.id, p.name, p.short_description, p.description, p.price, p.original_price, p.image, " +
                     "p.category_id, p.status, p.stock, p.sold_count, p.created_at, p.updated_at, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " p " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (p.name LIKE ? OR p.short_description LIKE ? OR p.description LIKE ?)");
            String searchPattern = "%" + search.trim() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        if (categoryId != null && categoryId > 0) {
            sql.append(" AND p.category_id = ?");
            params.add(categoryId);
        }

        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND p.status = ?");
            params.add(status.trim());
        }

        if (createdFrom != null) {
            sql.append(" AND p.created_at >= ?");
            params.add(Timestamp.from(createdFrom));
        }
        if (createdTo != null) {
            sql.append(" AND p.created_at <= ?");
            params.add(Timestamp.from(createdTo));
        }

        if (minPrice != null) {
            sql.append(" AND p.price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND p.price <= ?");
            params.add(maxPrice);
        }

        String validOrderBy = validateOrderBy(orderBy);
        String validSortDirection = (sortDirection != null && sortDirection.equalsIgnoreCase("DESC")) ? "DESC" : "ASC";
        sql.append(" ORDER BY p.").append(validOrderBy).append(" ").append(validSortDirection);

        sql.append(" OFFSET ? ROWS FETCH NEXT ? ROWS ONLY");
        params.add(offset);
        params.add(limit);

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                } else if (param instanceof Timestamp) {
                    statement.setTimestamp(i + 1, (Timestamp) param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Product> products = new ArrayList<>();
                while (resultSet.next()) {
                    products.add(mapResultSetToProduct(resultSet));
                }
                return products;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s with admin filters", TABLE), e);
        }
    }

    @Override
    public int countAll() throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + TABLE;

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1);
            }
            return 0;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s", TABLE), e);
        }
    }

    @Override
    public int countByDateRange(Instant startDate, Instant endDate) throws SQLException {
        String sql = "SELECT COUNT(*) FROM " + TABLE + " WHERE created_at >= ? AND created_at < ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setTimestamp(1, Timestamp.from(startDate));
            statement.setTimestamp(2, Timestamp.from(endDate));

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s by date range", TABLE), e);
        }
    }

    @Override
    public int countWithFilters(String search, Integer categoryId, String status, BigDecimal minPrice, BigDecimal maxPrice) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM " + TABLE + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        // Add search filter
        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (name LIKE ? OR short_description LIKE ? OR description LIKE ?)");
            String searchPattern = "%" + search.trim() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        // Add category filter
        if (categoryId != null && categoryId > 0) {
            sql.append(" AND category_id = ?");
            params.add(categoryId);
        }

        // Add status filter
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND status = ?");
            params.add(status.trim());
        }

        // Add price range filter
        if (minPrice != null) {
            sql.append(" AND price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND price <= ?");
            params.add(maxPrice);
        }

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s with filters", TABLE), e);
        }
    }

    @Override
    public int countWithAdminFilters(
        String search,
        Integer categoryId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minPrice,
        BigDecimal maxPrice
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM " + TABLE + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (name LIKE ? OR short_description LIKE ? OR description LIKE ?)");
            String searchPattern = "%" + search.trim() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        if (categoryId != null && categoryId > 0) {
            sql.append(" AND category_id = ?");
            params.add(categoryId);
        }

        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND status = ?");
            params.add(status.trim());
        }

        if (createdFrom != null) {
            sql.append(" AND created_at >= ?");
            params.add(Timestamp.from(createdFrom));
        }
        if (createdTo != null) {
            sql.append(" AND created_at <= ?");
            params.add(Timestamp.from(createdTo));
        }

        if (minPrice != null) {
            sql.append(" AND price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND price <= ?");
            params.add(maxPrice);
        }

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                } else if (param instanceof Timestamp) {
                    statement.setTimestamp(i + 1, (Timestamp) param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s with admin filters", TABLE), e);
        }
    }

    @Override
    public List<Product> findWithFiltersByCategoryIds(String search, List<Integer> categoryIds, String status, BigDecimal minPrice, BigDecimal maxPrice, String orderBy, String sortDirection, int limit, int offset) throws SQLException {
        if (categoryIds == null || categoryIds.isEmpty()) {
            return Collections.emptyList();
        }

        StringBuilder sql = new StringBuilder("SELECT " +
                     "p.id, p.name, p.short_description, p.description, p.price, p.original_price, p.image, " +
                     "p.category_id, p.status, p.stock, p.sold_count, p.created_at, p.updated_at, " +
                     "c.id AS cat_id, c.name AS category_name, c.description AS category_description, " +
                     "c.image AS category_image, c.parent_id AS category_parent_id, c.status AS category_status " +
                     "FROM " + TABLE + " p " +
                     "LEFT JOIN categories c ON p.category_id = c.id " +
                     "WHERE 1=1");
        List<Object> params = new ArrayList<>();

        // Add search filter
        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (p.name LIKE ? OR p.short_description LIKE ? OR p.description LIKE ?)");
            String searchPattern = "%" + search.trim() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        // Add category filter with IN clause
        sql.append(" AND p.category_id IN (");
        for (int i = 0; i < categoryIds.size(); i++) {
            if (i > 0) sql.append(", ");
            sql.append("?");
            params.add(categoryIds.get(i));
        }
        sql.append(")");

        // Add status filter
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND p.status = ?");
            params.add(status.trim());
        }

        // Add price range filter
        if (minPrice != null) {
            sql.append(" AND p.price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND p.price <= ?");
            params.add(maxPrice);
        }

        // Add order by (prefix with p. for product table)
        String validOrderBy = validateOrderBy(orderBy);
        String validSortDirection = (sortDirection != null && sortDirection.equalsIgnoreCase("DESC")) ? "DESC" : "ASC";
        sql.append(" ORDER BY p.").append(validOrderBy).append(" ").append(validSortDirection);

        // Add pagination
        sql.append(" OFFSET ? ROWS FETCH NEXT ? ROWS ONLY");
        params.add(offset);
        params.add(limit);

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Product> products = new ArrayList<>();
                while (resultSet.next()) {
                    products.add(mapResultSetToProduct(resultSet));
                }
                return products;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s with filters by category IDs", TABLE), e);
        }
    }

    @Override
    public int countWithFiltersByCategoryIds(String search, List<Integer> categoryIds, String status, BigDecimal minPrice, BigDecimal maxPrice) throws SQLException {
        if (categoryIds == null || categoryIds.isEmpty()) {
            return 0;
        }

        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM " + TABLE + " WHERE 1=1");
        List<Object> params = new ArrayList<>();

        // Add search filter
        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND (name LIKE ? OR short_description LIKE ? OR description LIKE ?)");
            String searchPattern = "%" + search.trim() + "%";
            params.add(searchPattern);
            params.add(searchPattern);
            params.add(searchPattern);
        }

        // Add category filter with IN clause
        sql.append(" AND category_id IN (");
        for (int i = 0; i < categoryIds.size(); i++) {
            if (i > 0) sql.append(", ");
            sql.append("?");
            params.add(categoryIds.get(i));
        }
        sql.append(")");

        // Add status filter
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND status = ?");
            params.add(status.trim());
        }

        // Add price range filter
        if (minPrice != null) {
            sql.append(" AND price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND price <= ?");
            params.add(maxPrice);
        }

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof String) {
                    statement.setString(i + 1, (String) param);
                } else if (param instanceof Integer) {
                    statement.setInt(i + 1, (Integer) param);
                } else if (param instanceof BigDecimal) {
                    statement.setBigDecimal(i + 1, (BigDecimal) param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to count %s with filters by category IDs", TABLE), e);
        }
    }

    @Override
    public Product create(Product product) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (name, short_description, description, price, original_price, image, category_id, status, stock, sold_count) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getShortDescription());
            statement.setString(3, product.getDescription());
            statement.setBigDecimal(4, product.getPrice());
            statement.setBigDecimal(5, product.getOriginalPrice());
            statement.setString(6, product.getImage());
            statement.setInt(7, product.getCategory() != null ? product.getCategory().getId() : 0);
            statement.setString(8, product.getStatus());
            statement.setInt(9, product.getStock());
            statement.setInt(10, product.getSoldCount());

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) product.setId(rs.getInt(1));
            }

            return product;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to create %s", TABLE), e);
        }
    }

    @Override
    public Product update(Product product) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET name = ?, short_description = ?, description = ?, price = ?, original_price = ?, " +
                     "image = ?, category_id = ?, status = ?, stock = ?, sold_count = ? WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {

            statement.setString(1, product.getName());
            statement.setString(2, product.getShortDescription());
            statement.setString(3, product.getDescription());
            statement.setBigDecimal(4, product.getPrice());
            statement.setBigDecimal(5, product.getOriginalPrice());
            statement.setString(6, product.getImage());
            statement.setInt(7, product.getCategory() != null ? product.getCategory().getId() : 0);
            statement.setString(8, product.getStatus());
            statement.setInt(9, product.getStock());
            statement.setInt(10, product.getSoldCount());
            statement.setInt(11, product.getId());

            statement.executeUpdate();
            return product;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to update %s by id %d", TABLE, product.getId()), e);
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
    public int deleteByIds(List<Integer> productIds) throws SQLException {
        if (productIds == null || productIds.isEmpty()) {
            return 0;
        }

        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < productIds.size(); i++) {
            if (i > 0) placeholders.append(", ");
            placeholders.append("?");
        }

        String sql = "DELETE FROM " + TABLE + " WHERE id IN (" + placeholders + ")";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            for (int i = 0; i < productIds.size(); i++) {
                statement.setInt(i + 1, productIds.get(i));
            }
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by ids", TABLE), e);
        }
    }

    /**
     * Validate and sanitize orderBy field to prevent SQL injection
     */
    private String validateOrderBy(String orderBy) {
        if (orderBy == null || orderBy.trim().isEmpty()) {
            return "id";
        }

        String sanitized = orderBy.trim().toLowerCase();
        // Whitelist of allowed columns
        String[] allowedColumns = {"id", "name", "price", "original_price", "category_id", "status", "stock", "sold_count", "created_at", "updated_at"};
        
        for (String column : allowedColumns) {
            if (sanitized.equals(column)) {
                return column;
            }
        }

        return "id"; // Default to id if invalid
    }

    private Product mapResultSetToProduct(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        // Load category object from joined result set (avoid N+1 query)
        Category category = null;
        int categoryIdValue = rs.getInt("category_id"); // Product's category_id
        if (!rs.wasNull() && categoryIdValue > 0) {
            // Check if category data exists in result set (from JOIN)
            int joinedCategoryId = rs.getInt("cat_id"); // Category's id from JOIN
            if (!rs.wasNull() && joinedCategoryId > 0) {
                Category parent = null;
                int parentId = rs.getInt("category_parent_id");
                if (!rs.wasNull() && parentId > 0) {
                    parent = new Category();
                    parent.setId(parentId);
                }

                category = new Category(
                    joinedCategoryId,
                    rs.getString("category_name"),
                    rs.getString("category_description"),
                    rs.getString("category_image"),
                    parent,
                    rs.getString("category_status"),
                    null, // createdAt not needed for category in product context
                    null  // updatedAt not needed for category in product context
                );
            }
        }

        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("short_description"),
                rs.getString("description"),
                rs.getBigDecimal("price"),
                rs.getBigDecimal("original_price"),
                rs.getString("image"),
                category,
                rs.getString("status"),
                rs.getInt("stock"),
                rs.getInt("sold_count"),
                createdAt,
                updatedAt
        );
    }
}
