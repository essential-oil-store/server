package database.manager;

import java.sql.Connection;

import exception.DatabaseException;

public interface DbManager {
    public void connect() throws DatabaseException;
    public void disconnect() throws DatabaseException;
    public Connection getConnection() throws DatabaseException;
    public boolean isConnected();
    public void beginTransaction() throws DatabaseException;
    public void commitTransaction() throws DatabaseException;
    public void rollbackTransaction() throws DatabaseException;
    public void endTransaction() throws DatabaseException;
}
