package service.admin.category.list;

import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.category.CategoryDAO;
import database.manager.DbManager;
import model.Category;

@RequestScoped
public class AdminCategoryListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CategoryDAO categoryDAO;

    public AdminCategoryListResult execute(AdminCategoryListCommand command) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<Category> allCategories = categoryDAO.findAll();
            List<Category> filtered = new ArrayList<>();

            for (Category category : allCategories) {
                if (!matchParent(category, command.getParentId(), command.getRoot())) {
                    continue;
                }
                if (!matchStatus(category, command.getStatus())) {
                    continue;
                }
                if (!matchCreatedAt(category, command.getCreatedFrom(), command.getCreatedTo())) {
                    continue;
                }
                if (!matchKeyword(category, command.getKeyword())) {
                    continue;
                }
                filtered.add(category);
            }

            sort(filtered, command.getOrderBy(), command.getSortDirection());

            int total = filtered.size();
            int start = Math.min(command.getOffset(), total);
            int end = Math.min(start + command.getLimit(), total);
            List<Category> pageItems = filtered.subList(start, end);

            dbManager.commitTransaction();
            return new AdminCategoryListResult(new ArrayList<>(pageItems), total, command.getLimit(),
                    command.getOffset());
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }

    /**
     * Check if category matches parent filter
     * 
     * @param category category to check
     * @param parentId parentId to check, null if dont want to filter by parentId
     * @param root     true if only want check current category is root (don't has
     *                 parent), false if want check current category matches with
     *                 parentId
     * @return true if matches, false otherwise
     */
    private boolean matchParent(Category category, Integer parentId, Boolean root) {
        if (Boolean.TRUE.equals(root)) {
            return category.getParent() == null;
        }
        if (parentId == null) {
            return true;
        }
        return category.getParent() != null && category.getParent().getId() == parentId;
    }

    private boolean matchStatus(Category category, String status) {
        if (status == null) {
            return true;
        }
        return status.equalsIgnoreCase(category.getStatus());
    }

    private boolean matchCreatedAt(Category category, Instant createdFrom, Instant createdTo) {
        Instant createdAt = category.getCreatedAt();
        if (createdFrom != null) {
            if (createdAt == null || createdAt.isBefore(createdFrom)) {
                return false;
            }
        }
        if (createdTo != null) {
            if (createdAt == null || createdAt.isAfter(createdTo)) {
                return false;
            }
        }
        return true;
    }

    private boolean matchKeyword(Category category, String keyword) {
        if (keyword == null) {
            return true;
        }
        String name = category.getName() != null ? category.getName().toLowerCase() : "";
        String description = category.getDescription() != null ? category.getDescription().toLowerCase() : "";
        return name.contains(keyword) || description.contains(keyword);
    }

    private void sort(List<Category> categories, String orderBy, String sortDirection) {
        Comparator<Category> comparator;
        switch (orderBy) {
            case "id":
                comparator = Comparator.comparingInt(Category::getId);
                break;
            case "name":
                comparator = Comparator.comparing(c -> c.getName() != null ? c.getName().toLowerCase() : "");
                break;
            case "status":
                comparator = Comparator.comparing(c -> c.getStatus() != null ? c.getStatus().toLowerCase() : "");
                break;
            case "parent_id":
                comparator = Comparator.comparing(c -> c.getParent() != null ? c.getParent().getId() : 0);
                break;
            case "updated_at":
                comparator = Comparator.comparing(Category::getUpdatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder()));
                break;
            case "created_at":
            default:
                comparator = Comparator.comparing(Category::getCreatedAt,
                        Comparator.nullsLast(Comparator.naturalOrder()));
                break;
        }

        categories.sort(comparator);
        if (!"ASC".equalsIgnoreCase(sortDirection)) {
            Collections.reverse(categories);
        }
    }
}
