package service.admin.category.update;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import exception.BusinessException;
import exception.ValidationException;
import model.Category;

@RequestScoped
public class AdminUpdateCategoryService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminUpdateCategoryResult execute(AdminUpdateCategoryCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            Category category = categoryDAO.findById(command.getCategoryId());
            if (category == null) {
                throw new BusinessException("Category not found");
            }
            if (category.getImage() == null || category.getImage().trim().isEmpty()) {
                throw new ValidationException("Category image is required. Please upload image before updating category");
            }

            if (command.getName() != null) {
                category.setName(command.getName());
            }
            if (command.getDescription() != null) {
                category.setDescription(command.getDescription());
            }
            if (command.getStatus() != null) {
                category.setStatus(command.getStatus());
            }

            if (Boolean.TRUE.equals(command.getSetRoot())) {
                category.setParent(null);
            } else if (command.getParentId() != null) {
                if (command.getParentId() == command.getCategoryId()) {
                    throw new BusinessException("Category cannot be parent of itself");
                }
                Category parent = categoryDAO.findById(command.getParentId());
                if (parent == null) {
                    throw new BusinessException("Parent category not found");
                }
                category.setParent(parent);
            }

            Category updated = categoryDAO.update(category);
            Category full = categoryDAO.findById(updated.getId());

            dbManager.commitTransaction();
            return new AdminUpdateCategoryResult(full != null ? full : updated);
        } catch (ValidationException | BusinessException e) {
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
