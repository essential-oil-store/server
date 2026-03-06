package service.admin.category.update;

import model.Category;

public class AdminUpdateCategoryResult {
    private final Category category;

    public AdminUpdateCategoryResult(Category category) {
        this.category = category;
    }

    public Category getCategory() { return category; }
}
