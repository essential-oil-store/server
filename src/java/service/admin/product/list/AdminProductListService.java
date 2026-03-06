package service.admin.product.list;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.product.ProductDAO;
import database.manager.DbManager;
import model.Product;

@RequestScoped
public class AdminProductListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private ProductDAO productDAO;

    public AdminProductListResult execute(AdminProductListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Product> products = productDAO.findWithAdminFilters(
                command.getKeyword(),
                command.getCategoryId(),
                command.getStatus(),
                command.getCreatedFrom(),
                command.getCreatedTo(),
                command.getMinPrice(),
                command.getMaxPrice(),
                command.getOrderBy(),
                command.getSortDirection(),
                command.getLimit(),
                command.getOffset()
            );
            int total = productDAO.countWithAdminFilters(
                command.getKeyword(),
                command.getCategoryId(),
                command.getStatus(),
                command.getCreatedFrom(),
                command.getCreatedTo(),
                command.getMinPrice(),
                command.getMaxPrice()
            );

            dbManager.commitTransaction();
            return new AdminProductListResult(products, total, command.getLimit(), command.getOffset());
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
