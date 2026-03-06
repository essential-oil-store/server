package gateway.rest.dto.admin.category.updateimage;

import util.UrlUtil;

public class AdminUpdateCategoryImageResponseDTO {
    public String image;
    public String imageUrl;

    public AdminUpdateCategoryImageResponseDTO() {
        //
    }

    public AdminUpdateCategoryImageResponseDTO(String image) {
        this.image = image;
        this.imageUrl = UrlUtil.getAssetUrl(image);
    }
}
