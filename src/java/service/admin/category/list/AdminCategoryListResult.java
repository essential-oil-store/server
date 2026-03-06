package service.admin.category.list;

import java.util.List;

import model.Category;

public class AdminCategoryListResult {
    private final List<Category> categories;
    private final int total;
    private final int limit;
    private final int offset;

    public AdminCategoryListResult(List<Category> categories, int total, int limit, int offset) {
        this.categories = categories;
        this.total = total;
        this.limit = limit;
        this.offset = offset;
    }

    public List<Category> getCategories() { return categories; }
    public int getTotal() { return total; }
    public int getLimit() { return limit; }
    public int getOffset() { return offset; }
}
