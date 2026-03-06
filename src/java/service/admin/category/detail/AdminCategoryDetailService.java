package service.admin.category.detail;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Category;

@RequestScoped
public class AdminCategoryDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminCategoryDetailResult execute(AdminCategoryDetailCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();
            Category category = categoryDAO.findById(command.getCategoryId());
            if (category == null) {
                throw new BusinessException("Category not found");
            }
            dbManager.commitTransaction();
            return new AdminCategoryDetailResult(category);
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
