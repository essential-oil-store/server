package service.websitesetting.update;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.websitesetting.WebsiteSettingDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.WebsiteSetting;

@RequestScoped
public class UpdateWebsiteSettingService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WebsiteSettingDAO websiteSettingDAO;

    public UpdateWebsiteSettingResult execute(UpdateWebsiteSettingCommand command)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            WebsiteSetting existing = websiteSettingDAO.findByName(command.getName());

            if (existing == null) {
                throw new BusinessException("Website setting not found");
            }

            existing.setValue(command.getValue());

            WebsiteSetting updated = websiteSettingDAO.update(existing);
            dbManager.commitTransaction();
            return new UpdateWebsiteSettingResult(updated);
        } catch (ValidationException | BusinessException e) {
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
