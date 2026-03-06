package service.admin.category.create;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Category;

@RequestScoped
public class AdminCreateCategoryService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminCreateCategoryResult execute(AdminCreateCategoryCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            Category parent = null;
            if (command.getParentId() != null) {
                parent = categoryDAO.findById(command.getParentId());
                if (parent == null) {
                    throw new BusinessException("Parent category not found");
                }
            }

            Category category = new Category();
            category.setName(command.getName());
            category.setDescription(command.getDescription());
            category.setImage(command.getImage());
            category.setParent(parent);
            category.setStatus(command.getStatus());

            Category created = categoryDAO.create(category);
            Category full = categoryDAO.findById(created.getId());

            dbManager.commitTransaction();
            return new AdminCreateCategoryResult(full != null ? full : created);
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
