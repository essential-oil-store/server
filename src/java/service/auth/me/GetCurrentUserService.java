package service.auth.me;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.user.UserDAO;
import database.manager.DbManager;
import exception.AuthenticationException;
import io.jsonwebtoken.Claims;
import model.User;
import util.JwtUtil;

@RequestScoped
public class GetCurrentUserService {
    @Inject
    private DbManager dbManager;

    @Inject
    private UserDAO userDAO;

    public GetCurrentUserResult execute(GetCurrentUserCommand command) throws AuthenticationException, SQLException {
        try {
            dbManager.beginTransaction();

            Claims claims;
            try {
                claims = JwtUtil.verifyAccessToken(command.getAccessToken());
            } catch (Exception e) {
                throw new AuthenticationException("Invalid or expired access token");
            }

            String userId = claims.getSubject();
            if (userId == null || userId.trim().isEmpty()) {
                throw new AuthenticationException("Invalid token: user ID not found");
            }

            int id = Integer.parseInt(userId);
            User user = userDAO.findById(id);
            if (user == null) {
                throw new AuthenticationException("User not found");
            }

            if (user.getStatus() != null && !user.getStatus().equals(User.STATUS_ACTIVE)) {
                throw new AuthenticationException("User account is not active");
            }

            dbManager.commitTransaction();
            return new GetCurrentUserResult(user);
        } catch (AuthenticationException e) {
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
