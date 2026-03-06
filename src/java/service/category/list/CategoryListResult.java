package service.category.list;

import java.util.List;

import model.Category;

public class CategoryListResult {
    private List<Category> categories;

    public CategoryListResult(List<Category> categories) {
        this.categories = categories;
    }

    public List<Category> getCategories() {
        return categories;
    }
}
