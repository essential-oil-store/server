package gateway.rest.dto.admin.product.list;

public class PaginationResponseDTO {
    public int total;
    public int limit;
    public int offset;
    public int page;
    public int totalPages;

    public PaginationResponseDTO() {
        //
    }

    public PaginationResponseDTO(int total, int limit, int offset) {
        this.total = total;
        this.limit = limit;
        this.offset = offset;
        this.page = (limit <= 0) ? 1 : (offset / limit) + 1;
        this.totalPages = (limit <= 0) ? 0 : (int) Math.ceil((double) total / limit);
    }
}
