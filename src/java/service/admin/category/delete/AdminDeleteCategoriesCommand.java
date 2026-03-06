package service.admin.category.delete;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import exception.ValidationException;

public class AdminDeleteCategoriesCommand {
    private final List<Integer> categoryIds;

    public AdminDeleteCategoriesCommand(List<Integer> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) {
            throw new ValidationException("categoryIds is required");
        }

        Set<Integer> uniqueIds = new LinkedHashSet<>();
        for (Integer id : categoryIds) {
            if (id == null || id <= 0) {
                throw new ValidationException("Each categoryId must be greater than 0");
            }
            uniqueIds.add(id);
        }
        this.categoryIds = new ArrayList<>(uniqueIds);
    }

    public List<Integer> getCategoryIds() { return categoryIds; }
}
