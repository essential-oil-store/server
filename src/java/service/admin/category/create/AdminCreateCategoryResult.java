package service.admin.category.create;

import model.Category;

public class AdminCreateCategoryResult {
    private final Category category;

    public AdminCreateCategoryResult(Category category) {
        this.category = category;
    }

    public Category getCategory() { return category; }
}
