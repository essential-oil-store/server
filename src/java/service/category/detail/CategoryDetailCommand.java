package service.category.detail;

import exception.ValidationException;

public class CategoryDetailCommand {
    private int id;

    public CategoryDetailCommand(Integer id) throws ValidationException {
        if (id == null || id <= 0) {
            throw new ValidationException("Category ID is required");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
