package service.product.detail;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.product.ProductDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Product;

@RequestScoped
public class ProductDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private ProductDAO productDAO;

    public ProductDetailResult execute(ProductDetailCommand command) throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            Product product = productDAO.findById(command.getId());
            if (product == null) {
                throw new BusinessException("Product not found");
            }

            dbManager.commitTransaction();
            return new ProductDetailResult(product);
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
