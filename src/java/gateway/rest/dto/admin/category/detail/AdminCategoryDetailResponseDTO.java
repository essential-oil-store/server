package gateway.rest.dto.admin.category.detail;

import gateway.rest.dto.admin.category.AdminCategoryResponseDTO;
import model.Category;

public class AdminCategoryDetailResponseDTO {
    public AdminCategoryResponseDTO category;

    public AdminCategoryDetailResponseDTO() {
        //
    }

    public AdminCategoryDetailResponseDTO(Category category) {
        this.category = new AdminCategoryResponseDTO(category);
    }
}
