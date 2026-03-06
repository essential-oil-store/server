package dao.websitesetting.sqlserver.jdbc;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

import dao.websitesetting.WebsiteSettingDAO;
import database.manager.DbManager;
import model.WebsiteSetting;

@ApplicationScoped
public class SqlServerJdbcWebsiteSettingDAO implements WebsiteSettingDAO {
    @Inject
    private DbManager dbManager;

    private static final String TABLE = "website_settings";

    @Override
    public WebsiteSetting findById(int id) throws SQLException {
        String sql = "SELECT TOP (1) id, name, value, created_at, updated_at " +
                "FROM " + TABLE + " WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next())
                    return null;
                return mapResultSetToWebsiteSetting(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by id %d", TABLE, id), e);
        }
    }

    @Override
    public WebsiteSetting findByName(String name) throws SQLException {
        String sql = "SELECT TOP (1) id, name, value, created_at, updated_at " +
                "FROM " + TABLE + " WHERE name = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {
            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next())
                    return null;
                return mapResultSetToWebsiteSetting(resultSet);
            }
        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find %s by name %s", TABLE, name), e);
        }
    }

    @Override
    public List<WebsiteSetting> findAll() throws SQLException {
        String sql = "SELECT id, name, value, created_at, updated_at " +
                "FROM " + TABLE + " ORDER BY created_at ASC, id ASC";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql);
                ResultSet resultSet = statement.executeQuery()) {

            List<WebsiteSetting> settings = new ArrayList<>();
            while (resultSet.next()) {
                settings.add(mapResultSetToWebsiteSetting(resultSet));
            }
            return settings;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to find all %s", TABLE), e);
        }
    }

    @Override
    public WebsiteSetting create(WebsiteSetting setting) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (name, value) VALUES (?, ?)";

        try (PreparedStatement statement = dbManager.getConnection()
                .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, setting.getName());
            statement.setString(2, setting.getValue());

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next())
                    setting.setId(rs.getInt(1));
            }

            return setting;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to create %s", TABLE), e);
        }
    }

    @Override
    public WebsiteSetting update(WebsiteSetting setting) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET name = ?, value = ?, updated_at = GETDATE() " +
                "WHERE id = ?";

        try (PreparedStatement statement = dbManager.getConnection().prepareStatement(sql)) {

            statement.setString(1, setting.getName());
            statement.setString(2, setting.getValue());
            statement.setInt(3, setting.getId());

            statement.executeUpdate();
            return setting;

        } catch (SQLException e) {
            throw new SQLException(String.format("Failed to update %s by id %d", TABLE, setting.getId()), e);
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

    private WebsiteSetting mapResultSetToWebsiteSetting(ResultSet rs) throws SQLException {
        Timestamp createdTs = rs.getTimestamp("created_at");
        Timestamp updatedTs = rs.getTimestamp("updated_at");

        Instant createdAt = (createdTs != null) ? createdTs.toInstant() : null;
        Instant updatedAt = (updatedTs != null) ? updatedTs.toInstant() : null;

        return new WebsiteSetting(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("value"),
                createdAt,
                updatedAt);
    }
}
