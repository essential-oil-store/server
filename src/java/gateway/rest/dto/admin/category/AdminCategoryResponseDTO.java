package gateway.rest.dto.admin.category;

import model.Category;
import util.UrlUtil;

public class AdminCategoryResponseDTO {
    public int id;
    public String name;
    public String description;
    public String image;
    public Integer parentId;
    public String status;

    public AdminCategoryResponseDTO() {
        //
    }

    public AdminCategoryResponseDTO(Category category) {
        this.id = category.getId();
        this.name = category.getName();
        this.description = category.getDescription();
        this.image = UrlUtil.getAssetUrl(category.getImage());
        this.parentId = category.getParent() != null ? category.getParent().getId() : null;
        this.status = category.getStatus();
    }
}
