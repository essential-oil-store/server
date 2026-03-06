package gateway.rest.dto.admin.user.delete;

public class AdminDeleteUsersResponseDTO {
    public int requestedCount;
    public int deletedCount;

    public AdminDeleteUsersResponseDTO() {
        //
    }

    public AdminDeleteUsersResponseDTO(int requestedCount, int deletedCount) {
        this.requestedCount = requestedCount;
        this.deletedCount = deletedCount;
    }
}
