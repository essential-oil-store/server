package service.websitesetting.delete;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.websitesetting.WebsiteSettingDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.WebsiteSetting;

@RequestScoped
public class DeleteWebsiteSettingService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WebsiteSettingDAO websiteSettingDAO;

    public DeleteWebsiteSettingResult execute(DeleteWebsiteSettingCommand command)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            if (command.getId() == null && (command.getName() == null || command.getName().trim().isEmpty())) {
                throw new ValidationException("Either id or name must be provided");
            }

            WebsiteSetting existing;
            if (command.getId() != null) {
                existing = websiteSettingDAO.findById(command.getId());
            } else {
                existing = websiteSettingDAO.findByName(command.getName());
            }

            if (existing == null) {
                throw new BusinessException("Website setting not found");
            }

            websiteSettingDAO.delete(existing.getId());
            dbManager.commitTransaction();
            return new DeleteWebsiteSettingResult();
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
