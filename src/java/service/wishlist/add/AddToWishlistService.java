package service.wishlist.add;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.product.ProductDAO;
import dao.wishlist.WishlistDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.Product;
import model.User;
import model.WishlistItem;

@RequestScoped
public class AddToWishlistService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WishlistDAO wishlistDAO;

    @Inject
    private ProductDAO productDAO;

    public AddToWishlistResult execute(AddToWishlistCommand command, User user)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            Product product = productDAO.findById(command.getProductId());
            if (product == null) {
                throw new BusinessException("Product not found");
            }

            boolean exists = wishlistDAO.exists(user.getId(), command.getProductId());
            if (exists) {
                throw new BusinessException("Product already in wishlist");
            }

            WishlistItem newItem = new WishlistItem();
            newItem.setUser(user);
            newItem.setProduct(product);
            newItem.setCreatedAt(Instant.now());
            newItem.setUpdatedAt(Instant.now());

            WishlistItem savedItem = wishlistDAO.create(newItem);
            dbManager.commitTransaction();
            return new AddToWishlistResult(savedItem);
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
