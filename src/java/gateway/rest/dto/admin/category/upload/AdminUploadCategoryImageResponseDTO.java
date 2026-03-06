package gateway.rest.dto.admin.category.upload;

import util.UrlUtil;

public class AdminUploadCategoryImageResponseDTO {
    public String image;
    public String imageUrl;

    public AdminUploadCategoryImageResponseDTO() {
        //
    }

    public AdminUploadCategoryImageResponseDTO(String image) {
        this.image = image;
        this.imageUrl = UrlUtil.getAssetUrl(image);
    }
}
