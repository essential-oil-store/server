package service.category.list;

public class CategoryListCommand {
    private Integer parentId;
    private Boolean root;
    private Boolean active;

    public CategoryListCommand(Integer parentId, Boolean root, Boolean active) {
        this.parentId = parentId;
        this.root = root;
        this.active = active;
    }

    public Integer getParentId() {
        return parentId;
    }

    public Boolean getRoot() {
        return root;
    }

    public Boolean getActive() {
        return active;
    }
}
