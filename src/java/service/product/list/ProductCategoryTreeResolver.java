package service.product.list;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import model.Category;

@RequestScoped
public class ProductCategoryTreeResolver {
    @Inject
    private CategoryDAO categoryDAO;

    public List<Integer> resolve(int categoryId) throws SQLException {
        Set<Integer> categoryIds = new HashSet<>();
        collect(categoryId, categoryIds);
        return new ArrayList<>(categoryIds);
    }

    private void collect(int categoryId, Set<Integer> categoryIds) throws SQLException {
        categoryIds.add(categoryId);
        List<Category> children = categoryDAO.findByParentId(categoryId);
        for (Category child : children) {
            collect(child.getId(), categoryIds);
        }
    }
}
