package service.cart.add;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.cart.CartDAO;
import dao.product.ProductDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.CartItem;
import model.Product;
import model.User;

@RequestScoped
public class AddToCartService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CartDAO cartDAO;

    @Inject
    private ProductDAO productDAO;

    public AddToCartResult execute(AddToCartCommand command, User user)
        throws ValidationException, BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            Product product = productDAO.findById(command.getProductId());
            if (product == null) {
                throw new BusinessException("Product not found");
            }

            if (!Product.STATUS_ACTIVE.equals(product.getStatus())) {
                throw new BusinessException("Product is not available");
            }

            if (product.getStock() <= 0) {
                throw new BusinessException("Product is out of stock");
            }

            CartItem existingItem = cartDAO.findByUserAndProduct(user.getId(), command.getProductId());

            if (existingItem != null) {
                int newQuantity = existingItem.getQuantity() + command.getQuantity();
                if (newQuantity > 100) {
                    throw new ValidationException("Total quantity cannot exceed 100");
                }
                if (newQuantity > product.getStock()) {
                    throw new BusinessException("Insufficient stock available");
                }
                existingItem.setQuantity(newQuantity);
                existingItem.setUpdatedAt(Instant.now());
                cartDAO.update(existingItem);
                dbManager.commitTransaction();
                return new AddToCartResult(existingItem);
            }

            if (command.getQuantity() > product.getStock()) {
                throw new BusinessException("Insufficient stock available");
            }
            CartItem newItem = new CartItem();
            newItem.setUser(user);
            newItem.setProduct(product);
            newItem.setQuantity(command.getQuantity());
            newItem.setCreatedAt(Instant.now());
            newItem.setUpdatedAt(Instant.now());

            CartItem savedItem = cartDAO.create(newItem);
            dbManager.commitTransaction();
            return new AddToCartResult(savedItem);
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
