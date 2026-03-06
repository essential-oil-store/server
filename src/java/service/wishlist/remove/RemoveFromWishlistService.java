package service.wishlist.remove;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.wishlist.WishlistDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.User;
import model.WishlistItem;

@RequestScoped
public class RemoveFromWishlistService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WishlistDAO wishlistDAO;

    public RemoveFromWishlistResult execute(RemoveFromWishlistCommand command, User user)
        throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            WishlistItem wishlistItem = wishlistDAO.findByUserAndProduct(user.getId(), command.getProductId());
            if (wishlistItem == null) {
                throw new BusinessException("Product not found in wishlist");
            }

            wishlistDAO.deleteByUserAndProduct(user.getId(), command.getProductId());

            dbManager.commitTransaction();
            return new RemoveFromWishlistResult();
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
