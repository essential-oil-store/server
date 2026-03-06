package gateway.rest.dto.admin.category.list;

public class AdminCategoryListRequestDTO {
    public Integer parentId;
    public Boolean root;
    public String status;
    public String createdFrom;
    public String createdTo;
    public String keyword;
    public String orderBy;
    public String sortDirection;
    public Integer page;
    public Integer limit;
}
