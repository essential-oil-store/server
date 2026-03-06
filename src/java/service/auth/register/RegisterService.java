package service.auth.register;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import constant.AssetConstants;
import dao.user.UserDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.User;
import util.PasswordUtil;

@RequestScoped
public class RegisterService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public RegisterResult execute(RegisterCommand command) throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            if (command.getEmail() == null || command.getEmail().trim().isEmpty()) {
                throw new ValidationException("Email is required");
            }

            if (command.getPassword() == null || command.getPassword().trim().isEmpty()) {
                throw new ValidationException("Password is required");
            }

            if (command.getPassword().length() < 6) {
                throw new ValidationException("Password must be at least 6 characters");
            }

            if (command.getFullName() == null || command.getFullName().trim().isEmpty()) {
                throw new ValidationException("Full name is required");
            }

            User existingUser = userDAO.findByEmail(command.getEmail().trim());
            if (existingUser != null) {
                throw new BusinessException("Email already exists");
            }

            User newUser = new User();
            newUser.setEmail(command.getEmail().trim().toLowerCase());
            newUser.setHashPassword(PasswordUtil.hashPassword(command.getPassword()));
            newUser.setFullName(command.getFullName().trim());
            newUser.setRole(User.ROLE_USER);
            newUser.setStatus(User.STATUS_ACTIVE);
            newUser.setAvatar(AssetConstants.DEFAULT_AVATAR_PATH);
            newUser.setCreatedAt(Instant.now());
            newUser.setUpdatedAt(Instant.now());

            userDAO.create(newUser);

            dbManager.commitTransaction();
            return new RegisterResult();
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
