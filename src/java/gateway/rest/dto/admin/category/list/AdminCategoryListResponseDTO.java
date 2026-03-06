package gateway.rest.dto.admin.category.list;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.admin.category.AdminCategoryResponseDTO;
import model.Category;

public class AdminCategoryListResponseDTO {
    public List<AdminCategoryResponseDTO> categories;
    public PaginationResponseDTO pagination;

    public AdminCategoryListResponseDTO() {
        //
    }

    public AdminCategoryListResponseDTO(List<Category> categories, int total, int limit, int offset) {
        this.categories = new ArrayList<>();
        for (Category category : categories) {
            this.categories.add(new AdminCategoryResponseDTO(category));
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }
}
