package gateway.rest.dto.admin.user.update;

import gateway.rest.dto.user.UserResponseDTO;
import model.User;

public class AdminUpdateUserResponseDTO {
    public UserResponseDTO user;

    public AdminUpdateUserResponseDTO() {
        //
    }

    public AdminUpdateUserResponseDTO(User user) {
        this.user = new UserResponseDTO(user);
    }
}
