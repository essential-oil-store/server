package service.cart.remove;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.cart.CartDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.CartItem;
import model.User;

@RequestScoped
public class RemoveCartItemService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CartDAO cartDAO;

    public RemoveCartItemResult execute(RemoveCartItemCommand command, User user)
        throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            CartItem cartItem = cartDAO.findById(command.getCartItemId());
            if (cartItem == null) {
                throw new BusinessException("Cart item not found");
            }

            if (cartItem.getUser().getId() != user.getId()) {
                throw new BusinessException("Cart item does not belong to user");
            }

            cartDAO.delete(command.getCartItemId());

            dbManager.commitTransaction();
            return new RemoveCartItemResult();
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
