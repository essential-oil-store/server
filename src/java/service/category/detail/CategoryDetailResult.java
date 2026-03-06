package service.category.detail;

import model.Category;

public class CategoryDetailResult {
    private Category category;

    public CategoryDetailResult(Category category) {
        this.category = category;
    }

    public Category getCategory() {
        return category;
    }
}
