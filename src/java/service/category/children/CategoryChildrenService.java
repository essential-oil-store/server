package service.category.children;

import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import model.Category;

@RequestScoped
public class CategoryChildrenService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public CategoryChildrenResult execute(CategoryChildrenCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Category> categories = categoryDAO.findByParentId(command.getParentId());

            dbManager.commitTransaction();
            return new CategoryChildrenResult(categories);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
