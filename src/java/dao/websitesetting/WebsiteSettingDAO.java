package dao.websitesetting;

import java.sql.SQLException;
import java.util.List;

import model.WebsiteSetting;

public interface WebsiteSettingDAO {
    public WebsiteSetting findById(int id) throws SQLException;
    public WebsiteSetting findByName(String name) throws SQLException;
    public List<WebsiteSetting> findAll() throws SQLException;
    public WebsiteSetting create(WebsiteSetting setting) throws SQLException;
    public WebsiteSetting update(WebsiteSetting setting) throws SQLException;
    public void delete(int id) throws SQLException;
}
