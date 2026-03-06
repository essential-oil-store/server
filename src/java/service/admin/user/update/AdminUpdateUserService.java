package service.admin.user.update;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.User;
import util.PasswordUtil;

@RequestScoped
public class AdminUpdateUserService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public AdminUpdateUserResult execute(AdminUpdateUserCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User user = userDAO.findById(command.getUserId());
            if (user == null) {
                throw new BusinessException("User not found");
            }

            if (command.getEmail() != null) {
                User userByEmail = userDAO.findByEmail(command.getEmail());
                if (userByEmail != null && userByEmail.getId() != user.getId()) {
                    throw new BusinessException("Email already exists");
                }
                user.setEmail(command.getEmail());
            }
            if (command.getPassword() != null) {
                user.setHashPassword(PasswordUtil.hashPassword(command.getPassword()));
            }
            if (command.getFullName() != null) {
                user.setFullName(command.getFullName());
            }
            if (command.getAvatar() != null) {
                user.setAvatar(command.getAvatar());
            }
            if (command.getRole() != null) {
                user.setRole(command.getRole());
            }
            if (command.getStatus() != null) {
                user.setStatus(command.getStatus());
            }
            user.setUpdatedAt(Instant.now());

            User updatedUser = userDAO.update(user);

            dbManager.commitTransaction();
            return new AdminUpdateUserResult(updatedUser);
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
