package service.cart.update;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.cart.CartDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.CartItem;
import model.Product;
import model.User;

@RequestScoped
public class UpdateCartItemService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CartDAO cartDAO;

    public UpdateCartItemResult execute(UpdateCartItemCommand command, User user)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            CartItem cartItem = cartDAO.findById(command.getCartItemId());
            if (cartItem == null) {
                throw new BusinessException("Cart item not found");
            }

            if (cartItem.getUser().getId() != user.getId()) {
                throw new BusinessException("Cart item does not belong to user");
            }

            Product product = cartItem.getProduct();
            if (command.getQuantity() > product.getStock()) {
                throw new BusinessException("Insufficient stock available");
            }

            cartItem.setQuantity(command.getQuantity());
            cartItem.setUpdatedAt(Instant.now());
            cartDAO.update(cartItem);

            dbManager.commitTransaction();
            return new UpdateCartItemResult(cartItem);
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
