package gateway.rest.dto.admin.order.list;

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
        this.page = (offset / limit) + 1;
        this.totalPages = (int) Math.ceil((double) total / limit);
    }
}
