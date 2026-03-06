package service.auth.login;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.AuthenticationException;
import exception.ValidationException;
import model.User;
import util.JwtUtil;
import util.PasswordUtil;

@RequestScoped
public class LoginService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public LoginResult execute(LoginCommand command) throws ValidationException, AuthenticationException, SQLException {
        try {
            dbManager.beginTransaction();

            if (command.getEmail() == null || command.getEmail().trim().isEmpty()) {
                throw new ValidationException("Email is required");
            }

            if (command.getPassword() == null || command.getPassword().trim().isEmpty()) {
                throw new ValidationException("Password is required");
            }

            User user = userDAO.findByEmail(command.getEmail());
            if (user == null) {
                throw new AuthenticationException("Invalid email or password");
            }

            if (!PasswordUtil.verifyPassword(command.getPassword(), user.getHashPassword())) {
                throw new AuthenticationException("Invalid email or password");
            }

            if (user.getStatus() != null && !user.getStatus().equals(User.STATUS_ACTIVE)) {
                throw new AuthenticationException("User account is not active");
            }

            String accessToken = JwtUtil.generateAccessToken(String.valueOf(user.getId()));
            String refreshToken = JwtUtil.generateRefreshToken(String.valueOf(user.getId()));

            dbManager.commitTransaction();
            return new LoginResult(accessToken, refreshToken);
        } catch (ValidationException | AuthenticationException e) {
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
