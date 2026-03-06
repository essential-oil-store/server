package gateway.rest.dto.admin.user.list;

import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.user.UserResponseDTO;
import model.User;

public class AdminUserListResponseDTO {
    public List<UserResponseDTO> users;
    public PaginationResponseDTO pagination;

    public AdminUserListResponseDTO() {
        //
    }

    public AdminUserListResponseDTO(List<User> users, int total, int limit, int offset) {
        this.users = new ArrayList<>();
        for (User user : users) {
            this.users.add(new UserResponseDTO(user));
        }
        this.pagination = new PaginationResponseDTO(total, limit, offset);
    }
}
