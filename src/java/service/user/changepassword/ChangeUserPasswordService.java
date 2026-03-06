package service.user.changepassword;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.User;
import util.PasswordUtil;

@RequestScoped
public class ChangeUserPasswordService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public ChangeUserPasswordResult execute(ChangeUserPasswordCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User user = userDAO.findById(command.getCurrentUser().getId());
            if (user == null) {
                throw new BusinessException("User not found");
            }

            if (!PasswordUtil.verifyPassword(command.getCurrentPassword(), user.getHashPassword())) {
                throw new exception.ValidationException("Current password is incorrect");
            }

            user.setHashPassword(PasswordUtil.hashPassword(command.getNewPassword()));
            userDAO.update(user);

            dbManager.commitTransaction();
            return new ChangeUserPasswordResult(user);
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
