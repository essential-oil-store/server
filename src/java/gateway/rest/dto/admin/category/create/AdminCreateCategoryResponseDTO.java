package gateway.rest.dto.admin.category.create;

import gateway.rest.dto.admin.category.AdminCategoryResponseDTO;
import model.Category;

public class AdminCreateCategoryResponseDTO {
    public AdminCategoryResponseDTO category;

    public AdminCreateCategoryResponseDTO() {
        //
    }

    public AdminCreateCategoryResponseDTO(Category category) {
        this.category = new AdminCategoryResponseDTO(category);
    }
}
