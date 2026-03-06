package gateway.rest.dto.category;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import model.Category;
import util.UrlUtil;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CategoryResponseDTO {
    public int id;
    public String name;
    public String description;
    public String image;
    public Integer parentId;
    public String status;

    public CategoryResponseDTO() {
        //
    }

    public CategoryResponseDTO(Category category) {
        this.id = category.getId();
        this.name = category.getName();
        this.description = category.getDescription();
        this.image = UrlUtil.getAssetUrl(category.getImage());
        if (category.getParent() != null) {
            this.parentId = category.getParent().getId();
        } else {
            this.parentId = null;
        }
        this.status = category.getStatus();
    }
}
