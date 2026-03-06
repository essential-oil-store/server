package service.admin.user.delete;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;

@RequestScoped
public class AdminDeleteUsersService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public AdminDeleteUsersResult execute(AdminDeleteUsersCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            int deletedCount = userDAO.deleteByIds(command.getUserIds());

            dbManager.commitTransaction();
            return new AdminDeleteUsersResult(command.getUserIds().size(), deletedCount);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
