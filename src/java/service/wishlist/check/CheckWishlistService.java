package service.wishlist.check;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.wishlist.WishlistDAO;
import database.manager.DbManager;
import model.User;

@RequestScoped
public class CheckWishlistService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WishlistDAO wishlistDAO;

    public CheckWishlistResult execute(CheckWishlistCommand command, User user) throws SQLException {
        try {
            dbManager.beginTransaction();

            boolean exists = wishlistDAO.exists(user.getId(), command.getProductId());

            dbManager.commitTransaction();
            return new CheckWishlistResult(exists);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
