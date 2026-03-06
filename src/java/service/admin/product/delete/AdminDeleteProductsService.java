package service.admin.product.delete;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.product.ProductDAO;
import database.manager.DbManager;

@RequestScoped
public class AdminDeleteProductsService {
    @Inject
    private DbManager dbManager;

    @Inject
    private ProductDAO productDAO;

    public AdminDeleteProductsResult execute(AdminDeleteProductsCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            int deletedCount = productDAO.deleteByIds(command.getProductIds());

            dbManager.commitTransaction();
            return new AdminDeleteProductsResult(command.getProductIds().size(), deletedCount);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
