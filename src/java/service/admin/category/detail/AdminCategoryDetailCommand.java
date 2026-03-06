package service.admin.category.detail;

import exception.ValidationException;

public class AdminCategoryDetailCommand {
    private final int categoryId;

    public AdminCategoryDetailCommand(Integer categoryId) {
        if (categoryId == null || categoryId <= 0) {
            throw new ValidationException("id is required and must be greater than 0");
        }
        this.categoryId = categoryId;
    }

    public int getCategoryId() { return categoryId; }
}
