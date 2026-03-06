package service.websitesetting.create;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.websitesetting.WebsiteSettingDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.WebsiteSetting;

@RequestScoped
public class CreateWebsiteSettingService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WebsiteSettingDAO websiteSettingDAO;

    public CreateWebsiteSettingResult execute(CreateWebsiteSettingCommand command) throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            WebsiteSetting existing = websiteSettingDAO.findByName(command.getName());
            if (existing != null) {
                throw new BusinessException("Website setting with name '" + command.getName() + "' already exists");
            }

            WebsiteSetting setting = new WebsiteSetting();
            setting.setName(command.getName());
            setting.setValue(command.getValue());

            WebsiteSetting created = websiteSettingDAO.create(setting);
            dbManager.commitTransaction();
            return new CreateWebsiteSettingResult(created);
        } catch (BusinessException e) {
            dbManager.rollbackTransaction();
            throw e;
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
