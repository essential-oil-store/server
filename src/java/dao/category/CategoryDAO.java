package dao.category;

import java.sql.SQLException;
import java.util.List;

import model.Category;

public interface CategoryDAO {
    public Category findById(int id) throws SQLException;
    public List<Category> findAll() throws SQLException;
    public List<Category> findByParentId(Integer parentId) throws SQLException;
    public List<Category> findRootCategories() throws SQLException;
    public List<Category> findActiveCategories() throws SQLException;
    public Category create(Category category) throws SQLException;
    public Category update(Category category) throws SQLException;
    public void delete(int id) throws SQLException;
}
