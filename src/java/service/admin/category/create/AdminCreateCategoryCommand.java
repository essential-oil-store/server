package service.admin.category.create;

import exception.ValidationException;
import model.Category;

public class AdminCreateCategoryCommand {
    private static final int NAME_MIN_LENGTH = 2;
    private static final int NAME_MAX_LENGTH = 255;
    private static final int DESCRIPTION_MAX_LENGTH = 2000;

    private final String name;
    private final String description;
    private final String image;
    private final Integer parentId;
    private final String status;

    public AdminCreateCategoryCommand(String name, String description, String image, Integer parentId, String status) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("name is required");
        }
        String normalizedName = name.trim();
        if (normalizedName.length() < NAME_MIN_LENGTH) {
            throw new ValidationException("name is too short");
        }
        if (normalizedName.length() > NAME_MAX_LENGTH) {
            throw new ValidationException("name cannot exceed " + NAME_MAX_LENGTH + " characters");
        }
        this.name = normalizedName;

        String normalizedDescription = description == null ? "" : description.trim();
        if (normalizedDescription.length() > DESCRIPTION_MAX_LENGTH) {
            throw new ValidationException("description cannot exceed " + DESCRIPTION_MAX_LENGTH + " characters");
        }
        this.description = normalizedDescription;

        if (image == null || image.trim().isEmpty()) {
            throw new ValidationException("image is required. Please upload image first");
        }
        String normalizedImage = image.trim();
        if (!normalizedImage.startsWith("/uploads/categories/")) {
            throw new ValidationException("image must be uploaded via category upload API");
        }
        this.image = normalizedImage;

        if (parentId != null && parentId <= 0) {
            throw new ValidationException("parentId must be greater than 0");
        }
        this.parentId = parentId;

        String normalizedStatus = status == null || status.trim().isEmpty() ? Category.STATUS_ACTIVE : status.trim().toLowerCase();
        if (!Category.STATUS_ACTIVE.equals(normalizedStatus) && !Category.STATUS_INACTIVE.equals(normalizedStatus)) {
            throw new ValidationException("Invalid status. Must be active or inactive");
        }
        this.status = normalizedStatus;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public Integer getParentId() { return parentId; }
    public String getStatus() { return status; }
}
