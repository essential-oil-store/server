package service.admin.category.updateimage;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Category;

@RequestScoped
public class AdminUpdateCategoryImageService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminUpdateCategoryImageResult execute(AdminUpdateCategoryImageCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            Category category = categoryDAO.findById(command.getCategoryId());
            if (category == null) {
                throw new BusinessException("Category not found");
            }

            category.setImage(command.getImage());
            Category updated = categoryDAO.update(category);
            Category full = categoryDAO.findById(updated.getId());

            dbManager.commitTransaction();
            return new AdminUpdateCategoryImageResult(full != null ? full : updated);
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
