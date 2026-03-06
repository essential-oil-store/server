package service.category.root;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import model.Category;

@RequestScoped
public class CategoryRootService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public CategoryRootResult execute(CategoryRootCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Category> categories = categoryDAO.findRootCategories();

            dbManager.commitTransaction();
            return new CategoryRootResult(categories);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
