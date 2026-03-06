package gateway.rest.dto.category;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import model.Category;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryListResponseDTO {
    public List<CategoryResponseDTO> categories;

    public CategoryListResponseDTO() {
        //
    }

    public CategoryListResponseDTO(List<Category> categories) {
        this.categories = new ArrayList<>();
        for (Category category : categories) {
            this.categories.add(new CategoryResponseDTO(category));
        }
    }
}
