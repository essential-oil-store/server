package service.admin.product.update;

import java.sql.SQLException;
import java.time.Instant;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import dao.product.ProductDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Category;
import model.Product;

@RequestScoped
public class AdminUpdateProductService {
    @Inject
    private DbManager dbManager;

    @Inject
    private ProductDAO productDAO;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminUpdateProductResult execute(AdminUpdateProductCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            Product product = productDAO.findById(command.getProductId());
            if (product == null) {
                throw new BusinessException("Product not found");
            }

            if (command.getCategoryId() != null) {
                Category category = categoryDAO.findById(command.getCategoryId());
                if (category == null) {
                    throw new BusinessException("Category not found");
                }
                product.setCategory(category);
            }

            if (command.getName() != null) {
                product.setName(command.getName());
            }
            if (command.getShortDescription() != null) {
                product.setShortDescription(command.getShortDescription());
            }
            if (command.getDescription() != null) {
                product.setDescription(command.getDescription());
            }
            if (command.getPrice() != null) {
                product.setPrice(command.getPrice());
            }
            if (command.getOriginalPrice() != null) {
                product.setOriginalPrice(command.getOriginalPrice());
            }
            if (command.getImage() != null) {
                product.setImage(command.getImage());
            }
            if (command.getStatus() != null) {
                product.setStatus(command.getStatus());
            }
            if (command.getStock() != null) {
                product.setStock(command.getStock());
            }
            if (command.getSoldCount() != null) {
                product.setSoldCount(command.getSoldCount());
            }
            product.setUpdatedAt(Instant.now());

            Product updatedProduct = productDAO.update(product);

            dbManager.commitTransaction();
            return new AdminUpdateProductResult(updatedProduct);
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
