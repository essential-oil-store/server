package gateway.rest.dto.admin.user.detail;

import gateway.rest.dto.user.UserResponseDTO;
import model.User;

public class AdminUserDetailResponseDTO {
    public UserResponseDTO user;

    public AdminUserDetailResponseDTO() {
        //
    }

    public AdminUserDetailResponseDTO(User user) {
        this.user = new UserResponseDTO(user);
    }
}
