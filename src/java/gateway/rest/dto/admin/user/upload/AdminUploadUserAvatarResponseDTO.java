package gateway.rest.dto.admin.user.upload;

import util.UrlUtil;

public class AdminUploadUserAvatarResponseDTO {
    public String avatar;
    public String avatarUrl;

    public AdminUploadUserAvatarResponseDTO() {
        //
    }

    public AdminUploadUserAvatarResponseDTO(String avatar) {
        this.avatar = avatar;
        this.avatarUrl = UrlUtil.getAssetUrl(avatar);
    }
}
