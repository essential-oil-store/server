package service.product.list;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.product.ProductDAO;
import database.manager.DbManager;
import exception.ValidationException;
import model.Product;

@RequestScoped
public class ProductListService {
    @Inject
    private DbManager dbManager;

    @Inject
    private ProductDAO productDAO;

    @Inject
    private ProductCategoryTreeResolver productCategoryTreeResolver;

    public ProductListResult execute(ProductListCommand command) throws ValidationException, SQLException {
        try {
            dbManager.beginTransaction();

            Integer categoryId = command.getCategoryId();
            String search = command.getSearch();
            Boolean recursive = command.getRecursive();
            String status = command.getStatus();
            String orderBy = command.getOrderBy() != null ? command.getOrderBy() : "id";
            String sortDirection = command.getSortDirection() != null ? command.getSortDirection() : "ASC";
            int limit = command.getLimit();
            int offset = command.getOffset();

            if (limit > 100) {
                throw new ValidationException("Limit cannot exceed 100");
            }

            List<Product> products;
            int total;

            BigDecimal minPrice = command.getMinPrice();
            BigDecimal maxPrice = command.getMaxPrice();

            if (categoryId != null && recursive != null && recursive) {
                List<Integer> categoryIds = productCategoryTreeResolver.resolve(categoryId);

                if (categoryIds.isEmpty()) {
                    products = new ArrayList<>();
                    total = 0;
                } else {
                    products = productDAO.findWithFiltersByCategoryIds(
                        search,
                        categoryIds,
                        status,
                        minPrice,
                        maxPrice,
                        orderBy,
                        sortDirection,
                        limit,
                        offset
                    );
                    total = productDAO.countWithFiltersByCategoryIds(search, categoryIds, status, minPrice, maxPrice);
                }
            } else {
                products = productDAO.findWithFilters(
                    search,
                    categoryId,
                    status,
                    minPrice,
                    maxPrice,
                    orderBy,
                    sortDirection,
                    limit,
                    offset
                );
                total = productDAO.countWithFilters(search, categoryId, status, minPrice, maxPrice);
            }

            dbManager.commitTransaction();
            return new ProductListResult(products, total, limit, offset);
        } catch (ValidationException e) {
            dbManager.rollbackTransaction();
            throw e;
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
