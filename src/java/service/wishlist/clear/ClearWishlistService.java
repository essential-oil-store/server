package service.wishlist.clear;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.wishlist.WishlistDAO;
import database.manager.DbManager;
import model.User;

@RequestScoped
public class ClearWishlistService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WishlistDAO wishlistDAO;

    public ClearWishlistResult execute(ClearWishlistCommand command, User user) throws SQLException {
        try {
            dbManager.beginTransaction();

            wishlistDAO.deleteByUserId(user.getId());

            dbManager.commitTransaction();
            return new ClearWishlistResult();
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
