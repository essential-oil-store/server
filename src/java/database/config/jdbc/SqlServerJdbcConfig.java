package database.config.jdbc;

import javax.enterprise.context.ApplicationScoped;

import util.PropertiesUtil;

@ApplicationScoped
public class SqlServerJdbcConfig {
    private static final String PROPERTIES_FILE = "database/sqlserver-jdbc";
    
    private String driver;
    private String url;
    private String username;
    private String password;

    public SqlServerJdbcConfig() {
        this.driver = PropertiesUtil.getProperty(PROPERTIES_FILE, "db.driver");
        this.url = PropertiesUtil.getProperty(PROPERTIES_FILE, "db.url");
        this.username = PropertiesUtil.getProperty(PROPERTIES_FILE, "db.username");
        this.password = PropertiesUtil.getProperty(PROPERTIES_FILE, "db.password");
    }

    public String getDriver() {
        return driver;
    }

    public String getUrl() {
        return url;
    }

    public String getUsername() {
        return username;
    }
    
    public String getPassword() {
        return password;
    }
}
