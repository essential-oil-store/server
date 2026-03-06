package service.admin.category.update;

import exception.ValidationException;
import model.Category;

public class AdminUpdateCategoryCommand {
    private static final int NAME_MIN_LENGTH = 2;
    private static final int NAME_MAX_LENGTH = 255;
    private static final int DESCRIPTION_MAX_LENGTH = 2000;

    private final int categoryId;
    private final String name;
    private final String description;
    private final Integer parentId;
    private final Boolean setRoot;
    private final String status;

    public AdminUpdateCategoryCommand(Integer categoryId, String name, String description, Integer parentId, Boolean setRoot, String status) {
        if (categoryId == null || categoryId <= 0) {
            throw new ValidationException("categoryId is required and must be greater than 0");
        }
        this.categoryId = categoryId;

        if (name != null) {
            String normalizedName = name.trim();
            if (normalizedName.isEmpty()) {
                throw new ValidationException("name cannot be empty");
            }
            if (normalizedName.length() < NAME_MIN_LENGTH) {
                throw new ValidationException("name is too short");
            }
            if (normalizedName.length() > NAME_MAX_LENGTH) {
                throw new ValidationException("name cannot exceed " + NAME_MAX_LENGTH + " characters");
            }
            this.name = normalizedName;
        } else {
            this.name = null;
        }

        if (description != null) {
            String normalizedDescription = description.trim();
            if (normalizedDescription.length() > DESCRIPTION_MAX_LENGTH) {
                throw new ValidationException("description cannot exceed " + DESCRIPTION_MAX_LENGTH + " characters");
            }
            this.description = normalizedDescription;
        } else {
            this.description = null;
        }

        if (parentId != null && parentId <= 0) {
            throw new ValidationException("parentId must be greater than 0");
        }
        if (parentId != null && Boolean.TRUE.equals(setRoot)) {
            throw new ValidationException("Cannot set both parentId and setRoot=true");
        }
        this.parentId = parentId;
        this.setRoot = setRoot;

        String normalizedStatus = null;
        if (status != null && !status.trim().isEmpty()) {
            normalizedStatus = status.trim().toLowerCase();
            if (!Category.STATUS_ACTIVE.equals(normalizedStatus) && !Category.STATUS_INACTIVE.equals(normalizedStatus)) {
                throw new ValidationException("Invalid status. Must be active or inactive");
            }
        }
        this.status = normalizedStatus;

        if (this.name == null && this.description == null && this.parentId == null && !Boolean.TRUE.equals(this.setRoot) && this.status == null) {
            throw new ValidationException("At least one field must be provided to update");
        }
    }

    public int getCategoryId() { return categoryId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Integer getParentId() { return parentId; }
    public Boolean getSetRoot() { return setRoot; }
    public String getStatus() { return status; }
}
