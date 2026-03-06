package service.admin.category.delete;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;

@RequestScoped
public class AdminDeleteCategoriesService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminDeleteCategoriesResult execute(AdminDeleteCategoriesCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            int deletedCount = 0;
            for (Integer categoryId : command.getCategoryIds()) {
                categoryDAO.delete(categoryId);
                deletedCount++;
            }

            dbManager.commitTransaction();
            return new AdminDeleteCategoriesResult(command.getCategoryIds().size(), deletedCount);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
