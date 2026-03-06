package gateway.rest.dto.admin.category.update;

public class AdminUpdateCategoryRequestDTO {
    public Integer categoryId;
    public String name;
    public String description;
    public Integer parentId;
    public Boolean setRoot;
    public String status;
}
