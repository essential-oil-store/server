package service.admin.user.list;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import model.User;

@RequestScoped
public class AdminUserListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public AdminUserListResult execute(AdminUserListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<User> users = userDAO.findWithFilters(
                command.getRole(),
                command.getStatus(),
                command.getCreatedFrom(),
                command.getCreatedTo(),
                command.getKeyword(),
                command.getOrderBy(),
                command.getSortDirection(),
                command.getLimit(),
                command.getOffset()
            );
            int total = userDAO.countWithFilters(
                command.getRole(),
                command.getStatus(),
                command.getCreatedFrom(),
                command.getCreatedTo(),
                command.getKeyword()
            );

            dbManager.commitTransaction();
            return new AdminUserListResult(users, total, command.getLimit(), command.getOffset());
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
