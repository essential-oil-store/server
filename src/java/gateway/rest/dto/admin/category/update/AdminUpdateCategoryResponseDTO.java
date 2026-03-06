package gateway.rest.dto.admin.category.update;

import gateway.rest.dto.admin.category.AdminCategoryResponseDTO;
import model.Category;

public class AdminUpdateCategoryResponseDTO {
    public AdminCategoryResponseDTO category;

    public AdminUpdateCategoryResponseDTO() {
        //
    }

    public AdminUpdateCategoryResponseDTO(Category category) {
        this.category = new AdminCategoryResponseDTO(category);
    }
}
