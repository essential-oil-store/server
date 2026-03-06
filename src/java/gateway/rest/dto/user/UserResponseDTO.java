package gateway.rest.dto.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import model.User;
import util.UrlUtil;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserResponseDTO {
    public int id;
    public String email;
    public String fullName;
    public String avatar;
    public String role;
    public String status;

    public UserResponseDTO() {
        //
    }

    public UserResponseDTO(User user) {
        if (user == null) return;

        this.id = user.getId();
        this.email = user.getEmail();
        this.fullName = user.getFullName();
        this.avatar = UrlUtil.getAssetUrl(user.getAvatar());
        this.role = user.getRole();
        this.status = user.getStatus();
    }
}
