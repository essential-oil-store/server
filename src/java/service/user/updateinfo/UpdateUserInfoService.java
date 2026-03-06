package service.user.updateinfo;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.User;

@RequestScoped
public class UpdateUserInfoService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public UpdateUserInfoResult execute(UpdateUserInfoCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User user = userDAO.findById(command.getCurrentUser().getId());
            if (user == null) {
                throw new BusinessException("User not found");
            }

            user.setFullName(command.getFullName());
            userDAO.update(user);

            dbManager.commitTransaction();
            return new UpdateUserInfoResult(user);
        } catch (RuntimeException e) {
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
