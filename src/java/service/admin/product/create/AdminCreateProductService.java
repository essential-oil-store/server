package service.admin.product.create;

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
public class AdminCreateProductService {
    @Inject
    private DbManager dbManager;

    @Inject
    private ProductDAO productDAO;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminCreateProductResult execute(AdminCreateProductCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            Category category = categoryDAO.findById(command.getCategoryId());
            if (category == null) {
                throw new BusinessException("Category not found");
            }

            Product product = new Product();
            product.setName(command.getName());
            product.setShortDescription(command.getShortDescription());
            product.setDescription(command.getDescription());
            product.setPrice(command.getPrice());
            product.setOriginalPrice(command.getOriginalPrice());
            product.setImage(command.getImage());
            product.setCategory(category);
            product.setStatus(command.getStatus());
            product.setStock(command.getStock());
            product.setSoldCount(command.getSoldCount());
            product.setCreatedAt(Instant.now());
            product.setUpdatedAt(Instant.now());

            Product createdProduct = productDAO.create(product);

            dbManager.commitTransaction();
            return new AdminCreateProductResult(createdProduct);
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
