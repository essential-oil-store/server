package service.websitesetting.detail;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.websitesetting.WebsiteSettingDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.WebsiteSetting;

@RequestScoped
public class WebsiteSettingDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WebsiteSettingDAO websiteSettingDAO;

    public WebsiteSettingDetailResult execute(WebsiteSettingDetailCommand command)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            if (command.getId() == null && (command.getName() == null || command.getName().trim().isEmpty())) {
                throw new ValidationException("Either id or name must be provided");
            }

            WebsiteSetting setting = command.getId() != null
                ? websiteSettingDAO.findById(command.getId())
                : websiteSettingDAO.findByName(command.getName());

            if (setting == null) {
                throw new BusinessException("Website setting not found");
            }

            dbManager.commitTransaction();
            return new WebsiteSettingDetailResult(setting);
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
