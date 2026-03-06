package service.category.list;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import model.Category;

@RequestScoped
public class CategoryListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public CategoryListResult execute(CategoryListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Category> categories;
            if (command.getParentId() != null) {
                categories = categoryDAO.findByParentId(command.getParentId());
            } else if (command.getRoot() != null && command.getRoot()) {
                categories = categoryDAO.findRootCategories();
            } else if (command.getActive() != null && command.getActive()) {
                categories = categoryDAO.findActiveCategories();
            } else {
                categories = categoryDAO.findAll();
            }

            dbManager.commitTransaction();
            return new CategoryListResult(categories);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
