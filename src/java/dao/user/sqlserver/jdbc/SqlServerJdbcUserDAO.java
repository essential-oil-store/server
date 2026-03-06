package dao.user.sqlserver.jdbc;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import model.User;

@ApplicationScoped
public class SqlServerJdbcUserDAO implements UserDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "users";

    @Override
    public User findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) * FROM " + TABLE + " WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToUser(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public User findByEmail(String email) throws SQLException {
        String sql = "SELECT TOP (1) * FROM " + TABLE + " WHERE email = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) return null;
                return mapResultSetToUser(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by email %s", TABLE, email), e);
        }
    }

    @Override
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM " + TABLE;

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            List<User> users = new ArrayList<>();
            while (resultSet.next()) {
                users.add(mapResultSetToUser(resultSet));
            }
            return users;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find all %s", TABLE), e);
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
    public List<User> findWithFilters(
        String role,
        String status,
        Instant createdFrom,
        Instant createdTo,
        String keyword,
        String orderBy,
        String sortDirection,
        int limit,
        int offset
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT " +
                     "u.id, u.email, u.hash_password, u.full_name, u.avatar, " +
                     "u.role, u.status, u.created_at, u.updated_at " +
                     "FROM " + TABLE + " u " +
                     "WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (role != null && !role.trim().isEmpty()) {
            sql.append(" AND u.role = ?");
            params.add(role.trim().toLowerCase());
        }
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND u.status = ?");
            params.add(status.trim().toLowerCase());
        }
        if (createdFrom != null) {
            sql.append(" AND u.created_at >= ?");
            params.add(Timestamp.from(createdFrom));
        }
        if (createdTo != null) {
            sql.append(" AND u.created_at <= ?");
            params.add(Timestamp.from(createdTo));
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (u.email LIKE ? OR u.full_name LIKE ?)");
            String likeValue = "%" + keyword.trim() + "%";
            params.add(likeValue);
            params.add(likeValue);
        }

        String validOrderBy = validateOrderBy(orderBy);
        String validSortDirection = (sortDirection != null && sortDirection.equalsIgnoreCase("ASC")) ? "ASC" : "DESC";
        sql.append(" ORDER BY u.").append(validOrderBy).append(" ").append(validSortDirection);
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
                } else {
                    statement.setObject(i + 1, param);
                }
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                List<User> users = new ArrayList<>();
                while (resultSet.next()) {
                    users.add(mapResultSetToUser(resultSet));
                }
                return users;
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s with filters", TABLE), e);
        }
    }

    @Override
    public int countWithFilters(
        String role,
        String status,
        Instant createdFrom,
        Instant createdTo,
        String keyword
    ) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) AS total FROM " + TABLE + " u WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (role != null && !role.trim().isEmpty()) {
            sql.append(" AND u.role = ?");
            params.add(role.trim().toLowerCase());
        }
        if (status != null && !status.trim().isEmpty()) {
            sql.append(" AND u.status = ?");
            params.add(status.trim().toLowerCase());
        }
        if (createdFrom != null) {
            sql.append(" AND u.created_at >= ?");
            params.add(Timestamp.from(createdFrom));
        }
        if (createdTo != null) {
            sql.append(" AND u.created_at <= ?");
            params.add(Timestamp.from(createdTo));
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (u.email LIKE ? OR u.full_name LIKE ?)");
            String likeValue = "%" + keyword.trim() + "%";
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
    public User create(User user) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (email, hash_password, full_name, avatar, role, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, user.getEmail());
            statement.setString(2, user.getHashPassword());
            statement.setString(3, user.getFullName());
            statement.setString(4, user.getAvatar());
            statement.setString(5, user.getRole());
            statement.setString(6, user.getStatus());

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) user.setId(rs.getInt(1));
            }

            return user;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to create %s", TABLE), e);
        }
    }

    @Override
    public User update(User user) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET email = ?, hash_password = ?, full_name = ?, avatar = ?, role = ?, status = ?, updated_at = GETDATE() " +
                     "WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {

            statement.setString(1, user.getEmail());
            statement.setString(2, user.getHashPassword());
            statement.setString(3, user.getFullName());
            statement.setString(4, user.getAvatar());
            statement.setString(5, user.getRole());
            statement.setString(6, user.getStatus());
            statement.setInt(7, user.getId());

            statement.executeUpdate();
            return user;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to update %s by id %d", TABLE, user.getId()), e);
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
    public int deleteByIds(List<Integer> userIds) throws SQLException {
        if (userIds == null || userIds.isEmpty()) {
            return 0;
        }

        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < userIds.size(); i++) {
            if (i > 0) placeholders.append(", ");
            placeholders.append("?");
        }

        String sql = "DELETE FROM " + TABLE + " WHERE id IN (" + placeholders + ")";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            for (int i = 0; i < userIds.size(); i++) {
                statement.setInt(i + 1, userIds.get(i));
            }
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to delete %s by ids", TABLE), e);
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        return new User(
                rs.getInt("id"),
                rs.getString("email"),
                rs.getString("hash_password"),
                rs.getString("full_name"),
                rs.getString("avatar"),
                rs.getString("role"),
                rs.getString("status"),
                createdAt,
                updatedAt
        );
    }

    private String validateOrderBy(String orderBy) {
        if (orderBy == null || orderBy.trim().isEmpty()) return "created_at";
        String orderByTrimmed = orderBy.trim().toLowerCase();
        switch (orderByTrimmed) {
            case "id":
            case "email":
            case "full_name":
            case "role":
            case "status":
            case "created_at":
            case "updated_at":
                return orderByTrimmed;
            default:
                return "created_at";
        }
    }
}
