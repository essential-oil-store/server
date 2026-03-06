package gateway.rest.dto.category.children;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import gateway.rest.dto.category.CategoryResponseDTO;
import model.Category;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryChildrenResponseDTO {
    public List<CategoryResponseDTO> categories;

    public CategoryChildrenResponseDTO() {
        //
    }

    public CategoryChildrenResponseDTO(List<Category> categories) {
        this.categories = new ArrayList<>();
        for (Category category : categories) {
            this.categories.add(new CategoryResponseDTO(category));
        }
    }
}
