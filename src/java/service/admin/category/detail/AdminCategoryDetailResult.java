package service.admin.category.detail;

import model.Category;

public class AdminCategoryDetailResult {
    private final Category category;

    public AdminCategoryDetailResult(Category category) {
        this.category = category;
    }

    public Category getCategory() { return category; }
}
