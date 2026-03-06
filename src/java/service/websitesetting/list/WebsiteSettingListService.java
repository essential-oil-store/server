package service.websitesetting.list;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.websitesetting.WebsiteSettingDAO;
import database.manager.DbManager;
import model.WebsiteSetting;

@RequestScoped
public class WebsiteSettingListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WebsiteSettingDAO websiteSettingDAO;

    public WebsiteSettingListResult execute(WebsiteSettingListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();
            List<WebsiteSetting> settings = websiteSettingDAO.findAll();
            dbManager.commitTransaction();
            return new WebsiteSettingListResult(settings);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
