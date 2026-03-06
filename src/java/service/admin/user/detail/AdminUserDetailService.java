package service.admin.user.detail;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.User;

@RequestScoped
public class AdminUserDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public AdminUserDetailResult execute(AdminUserDetailCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User user = userDAO.findById(command.getUserId());
            if (user == null) {
                throw new BusinessException("User not found");
            }

            dbManager.commitTransaction();
            return new AdminUserDetailResult(user);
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
