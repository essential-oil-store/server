package service.category.detail;

import java.sql.SQLException;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import exception.BusinessException;
import model.Category;

@RequestScoped
public class CategoryDetailService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public CategoryDetailResult execute(CategoryDetailCommand command) throws BusinessException, SQLException {
        try {
            dbManager.beginTransaction();

            Category category = categoryDAO.findById(command.getId());
            if (category == null) {
                throw new BusinessException("Category not found");
            }

            dbManager.commitTransaction();
            return new CategoryDetailResult(category);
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
