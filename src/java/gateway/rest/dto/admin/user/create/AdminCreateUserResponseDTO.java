package gateway.rest.dto.admin.user.create;

import gateway.rest.dto.user.UserResponseDTO;
import model.User;

public class AdminCreateUserResponseDTO {
    public UserResponseDTO user;

    public AdminCreateUserResponseDTO() {
        //
    }

    public AdminCreateUserResponseDTO(User user) {
        this.user = new UserResponseDTO(user);
    }
}
