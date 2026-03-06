package gateway.rest.dto.admin.product.upload;

import util.UrlUtil;

public class AdminUploadProductImageResponseDTO {
    public String image;
    public String imageUrl;

    public AdminUploadProductImageResponseDTO() {
        //
    }

    public AdminUploadProductImageResponseDTO(String image) {
        this.image = image;
        this.imageUrl = UrlUtil.getAssetUrl(image);
    }
}
