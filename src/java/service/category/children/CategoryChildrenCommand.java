package service.category.children;

import exception.ValidationException;

public class CategoryChildrenCommand {
    private int parentId;

    public CategoryChildrenCommand(Integer parentId) throws ValidationException {
        if (parentId == null || parentId <= 0) {
            throw new ValidationException("Parent ID is required");
        }
        this.parentId = parentId;
    }

    public int getParentId() {
        return parentId;
    }
}
