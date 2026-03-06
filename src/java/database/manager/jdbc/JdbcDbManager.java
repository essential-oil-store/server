package database.manager.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import database.config.jdbc.SqlServerJdbcConfig;
import database.manager.DbManager;
import exception.DatabaseException;

@RequestScoped
public class JdbcDbManager implements DbManager {
    private Connection connection;

    @Inject
    private SqlServerJdbcConfig config;

    @Override
    public void connect() throws DatabaseException {
        try {
            if(this.isConnected()) return;

            Class.forName(this.config.getDriver());
            this.connection = DriverManager.getConnection(
                this.config.getUrl(),
                this.config.getUsername(),
                this.config.getPassword()
            );
        } catch (ClassNotFoundException e) {
            throw new DatabaseException("Failed to load JDBC driver", e);
        } catch (SQLException e) {
            throw new DatabaseException("Failed to connect to database", e);
        }
    }

    @Override
    public void disconnect() throws DatabaseException {
        try {
            if(!this.isConnected()) throw new DatabaseException("Not connected to database");
            
            this.connection.close();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to disconnect from database", e);
        }
    }

    @Override
    public Connection getConnection() throws DatabaseException {
        if(!this.isConnected()) throw new DatabaseException("Not connected to database");

        return this.connection;
    }

    @Override
    public boolean isConnected() {
        try {
            return this.connection != null 
                && !this.connection.isClosed() 
                && this.connection.isValid(1);
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void beginTransaction() throws DatabaseException {
        try {
            if(!this.isConnected()) this.connect();

            this.connection.setAutoCommit(false);
        } catch (SQLException e) {
            throw new DatabaseException("Failed to begin transaction", e);
        }
    }

    @Override
    public void commitTransaction() throws DatabaseException {
        try {
            if(!this.isConnected()) throw new DatabaseException("Not connected to database");

            this.connection.commit();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to commit transaction", e);
        }
    }

    @Override
    public void rollbackTransaction() throws DatabaseException {
        try {
            if(!this.isConnected()) throw new DatabaseException("Not connected to database");

            this.connection.rollback();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to rollback transaction", e);
        }
    }

    @Override
    public void endTransaction() throws DatabaseException {
        try {
            if(!this.isConnected()) throw new DatabaseException("Not connected to database");

            this.connection.close();
        } catch (SQLException e) {
            throw new DatabaseException("Failed to end transaction", e);
        }
    }
}
