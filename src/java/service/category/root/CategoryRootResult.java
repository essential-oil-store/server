package service.category.root;

import java.util.List;

import model.Category;

public class CategoryRootResult {
    private List<Category> categories;

    public CategoryRootResult(List<Category> categories) {
        this.categories = categories;
    }

    public List<Category> getCategories() {
        return categories;
    }
}
