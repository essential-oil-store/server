package service.admin.category.updateimage;

import exception.ValidationException;

public class AdminUpdateCategoryImageCommand {
    private final int categoryId;
    private final String image;

    public AdminUpdateCategoryImageCommand(Integer categoryId, String image) {
        if (categoryId == null || categoryId <= 0) {
            throw new ValidationException("categoryId is required and must be greater than 0");
        }
        if (image == null || image.trim().isEmpty()) {
            throw new ValidationException("image is required");
        }
        String normalizedImage = image.trim();
        if (!normalizedImage.startsWith("/uploads/categories/")) {
            throw new ValidationException("image must be uploaded via category upload API");
        }
        this.categoryId = categoryId;
        this.image = normalizedImage;
    }

    public int getCategoryId() { return categoryId; }
    public String getImage() { return image; }
}
