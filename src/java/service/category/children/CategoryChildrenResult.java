package service.category.children;

import java.util.List;

import model.Category;

public class CategoryChildrenResult {
    private List<Category> categories;

    public CategoryChildrenResult(List<Category> categories) {
        this.categories = categories;
    }

    public List<Category> getCategories() {
        return categories;
    }
}
