package service.user.updateavatar;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.User;

@RequestScoped
public class UpdateUserAvatarService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public UpdateUserAvatarResult execute(UpdateUserAvatarCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User user = userDAO.findById(command.getCurrentUser().getId());
            if (user == null) {
                throw new BusinessException("User not found");
            }

            user.setAvatar(command.getAvatar());
            userDAO.update(user);

            dbManager.commitTransaction();
            return new UpdateUserAvatarResult(user);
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
