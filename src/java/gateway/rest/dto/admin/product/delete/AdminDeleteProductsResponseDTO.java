package gateway.rest.dto.admin.product.delete;

public class AdminDeleteProductsResponseDTO {
    public int requestedCount;
    public int deletedCount;

    public AdminDeleteProductsResponseDTO() {
        //
    }

    public AdminDeleteProductsResponseDTO(int requestedCount, int deletedCount) {
        this.requestedCount = requestedCount;
        this.deletedCount = deletedCount;
    }
}
