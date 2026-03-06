package gateway.rest.dto.admin.order.delete;

public class AdminDeleteOrdersResponseDTO {
    public int requestedCount;
    public int deletedCount;

    public AdminDeleteOrdersResponseDTO() {
        //
    }

    public AdminDeleteOrdersResponseDTO(int requestedCount, int deletedCount) {
        this.requestedCount = requestedCount;
        this.deletedCount = deletedCount;
    }
}
