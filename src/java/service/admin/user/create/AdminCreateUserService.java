package service.admin.user.create;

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
public class AdminCreateUserService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public AdminCreateUserResult execute(AdminCreateUserCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            User existingUser = userDAO.findByEmail(command.getEmail());
            if (existingUser != null) {
                throw new BusinessException("Email already exists");
            }

            User newUser = new User();
            newUser.setEmail(command.getEmail());
            newUser.setHashPassword(PasswordUtil.hashPassword(command.getPassword()));
            newUser.setFullName(command.getFullName());
            newUser.setAvatar(command.getAvatar());
            newUser.setRole(command.getRole());
            newUser.setStatus(command.getStatus());
            newUser.setCreatedAt(Instant.now());
            newUser.setUpdatedAt(Instant.now());

            User savedUser = userDAO.create(newUser);

            dbManager.commitTransaction();
            return new AdminCreateUserResult(savedUser);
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
