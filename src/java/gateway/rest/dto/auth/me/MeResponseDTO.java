package gateway.rest.dto.auth.me;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import gateway.rest.dto.user.UserResponseDTO;
import model.User;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MeResponseDTO {
    public UserResponseDTO user;

    public MeResponseDTO() {
        //
    }

    public MeResponseDTO(User user) {
        this.user = new UserResponseDTO(user);
    }
}
