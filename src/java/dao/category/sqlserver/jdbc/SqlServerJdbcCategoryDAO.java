package dao.category.sqlserver.jdbc;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import model.Category;

@ApplicationScoped
public class SqlServerJdbcCategoryDAO implements CategoryDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "categories";

    @Override
    public Category findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) " +
                     "c.id, c.name, c.description, c.image, c.parent_id, c.status, c.created_at, c.updated_at, " +
                     "p.id AS parent_id_val, p.name AS parent_name, p.description AS parent_description, " +
                     "p.image AS parent_image, p.status AS parent_status " +
                     "FROM " + TABLE + " c " +
                     "LEFT JOIN " + TABLE + " p ON c.parent_id = p.id " +
                     "WHERE c.id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToCategory(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public List<Category> findAll() throws SQLException {
        String sql = "SELECT " +
                     "c.id, c.name, c.description, c.image, c.parent_id, c.status, c.created_at, c.updated_at, " +
                     "p.id AS parent_id_val, p.name AS parent_name, p.description AS parent_description, " +
                     "p.image AS parent_image, p.status AS parent_status " +
                     "FROM " + TABLE + " c " +
                     "LEFT JOIN " + TABLE + " p ON c.parent_id = p.id " +
                     "ORDER BY c.parent_id, c.name";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<Category> categories = new ArrayList<>();
            while (resultSet.next()) {
                categories.add(mapResultSetToCategory(resultSet));
            }
            return categories;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find all %s", TABLE), e);
        }
    }

    @Override
    public List<Category> findByParentId(Integer parentId) throws SQLException {
        String sql = "SELECT " +
                     "c.id, c.name, c.description, c.image, c.parent_id, c.status, c.created_at, c.updated_at, " +
                     "p.id AS parent_id_val, p.name AS parent_name, p.description AS parent_description, " +
                     "p.image AS parent_image, p.status AS parent_status " +
                     "FROM " + TABLE + " c " +
                     "LEFT JOIN " + TABLE + " p ON c.parent_id = p.id " +
                     "WHERE c.parent_id = ? ORDER BY c.name";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            if (parentId == null) {
                statement.setNull(1, Types.INTEGER);
            } else {
                statement.setInt(1, parentId);
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Category> categories = new ArrayList<>();
                while (resultSet.next()) {
                    categories.add(mapResultSetToCategory(resultSet));
                }
                return categories;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by parent_id", TABLE), e);
        }
    }

    @Override
    public List<Category> findRootCategories() throws SQLException {
        String sql = "SELECT " +
                     "c.id, c.name, c.description, c.image, c.parent_id, c.status, c.created_at, c.updated_at, " +
                     "p.id AS parent_id_val, p.name AS parent_name, p.description AS parent_description, " +
                     "p.image AS parent_image, p.status AS parent_status " +
                     "FROM " + TABLE + " c " +
                     "LEFT JOIN " + TABLE + " p ON c.parent_id = p.id " +
                     "WHERE c.parent_id IS NULL ORDER BY c.name";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<Category> categories = new ArrayList<>();
            while (resultSet.next()) {
                categories.add(mapResultSetToCategory(resultSet));
            }
            return categories;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find root %s", TABLE), e);
        }
    }

    @Override
    public List<Category> findActiveCategories() throws SQLException {
        String sql = "SELECT " +
                     "c.id, c.name, c.description, c.image, c.parent_id, c.status, c.created_at, c.updated_at, " +
                     "p.id AS parent_id_val, p.name AS parent_name, p.description AS parent_description, " +
                     "p.image AS parent_image, p.status AS parent_status " +
                     "FROM " + TABLE + " c " +
                     "LEFT JOIN " + TABLE + " p ON c.parent_id = p.id " +
                     "WHERE c.status = ? ORDER BY c.parent_id, c.name";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, Category.STATUS_ACTIVE);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Category> categories = new ArrayList<>();
                while (resultSet.next()) {
                    categories.add(mapResultSetToCategory(resultSet));
                }
                return categories;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find active %s", TABLE), e);
        }
    }

    @Override
    public Category create(Category category) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (name, description, image, parent_id, status) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, category.getName());
            statement.setString(2, category.getDescription());
            statement.setString(3, category.getImage());
            if (category.getParent() == null) {
                statement.setNull(4, Types.INTEGER);
            } else {
                statement.setInt(4, category.getParent().getId());
            }
            statement.setString(5, category.getStatus());

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) category.setId(rs.getInt(1));
            }

            return category;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to create %s", TABLE), e);
        }
    }

    @Override
    public Category update(Category category) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET name = ?, description = ?, image = ?, parent_id = ?, status = ? " +
                     "WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {

            statement.setString(1, category.getName());
            statement.setString(2, category.getDescription());
            statement.setString(3, category.getImage());
            if (category.getParent() == null) {
                statement.setNull(4, Types.INTEGER);
            } else {
                statement.setInt(4, category.getParent().getId());
            }
            statement.setString(5, category.getStatus());
            statement.setInt(6, category.getId());

            statement.executeUpdate();
            return category;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to update %s by id %d", TABLE, category.getId()), e);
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

    private Category mapResultSetToCategory(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        // Load parent category object from joined result set (avoid N+1 query)
        Category parent = null;
        int parentIdValue = rs.getInt("parent_id");
        if (!rs.wasNull() && parentIdValue > 0) {
            // Check if parent category data exists in result set (from JOIN)
            int joinedParentId = rs.getInt("parent_id_val");
            if (!rs.wasNull() && joinedParentId > 0) {
                parent = new Category(
                    joinedParentId,
                    rs.getString("parent_name"),
                    rs.getString("parent_description"),
                    rs.getString("parent_image"),
                    null, // Parent's parent is not loaded to avoid circular reference and complexity
                    rs.getString("parent_status"),
                    null, // createdAt not needed for parent in category context
                    null  // updatedAt not needed for parent in category context
                );
            }
        }

        return new Category(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getString("image"),
                parent,
                rs.getString("status"),
                createdAt,
                updatedAt
        );
    }
}
