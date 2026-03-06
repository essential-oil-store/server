package service.admin.category.updateimage;

import model.Category;

public class AdminUpdateCategoryImageResult {
    private final Category category;

    public AdminUpdateCategoryImageResult(Category category) {
        this.category = category;
    }

    public Category getCategory() { return category; }
}
