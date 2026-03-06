package gateway.rest.dto.admin.category.delete;

public class AdminDeleteCategoriesResponseDTO {
    public int requestedCount;
    public int deletedCount;

    public AdminDeleteCategoriesResponseDTO() {
        //
    }

    public AdminDeleteCategoriesResponseDTO(int requestedCount, int deletedCount) {
        this.requestedCount = requestedCount;
        this.deletedCount = deletedCount;
    }
}
