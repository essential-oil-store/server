package service.product.list;

import java.math.BigDecimal;

import exception.ValidationException;

public class ProductListCommand {
    private String search;
    private Integer categoryId;
    private Boolean recursive;
    private String status;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private String orderBy;
    private String sortDirection;
    private int limit;
    private int offset;

    public ProductListCommand(String search, Integer categoryId, Boolean recursive, String status, BigDecimal minPrice, BigDecimal maxPrice, String orderBy, String sortDirection, Integer limit, Integer offset) {
        this.search = search != null ? search.trim() : null;
        this.categoryId = categoryId;
        this.recursive = recursive != null ? recursive : false;
        this.status = status != null ? status.trim() : null;
        
        // Validate price range
        if (minPrice != null && minPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Min price must be greater than or equal to 0");
        }
        if (maxPrice != null && maxPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Max price must be greater than or equal to 0");
        }
        if (minPrice != null && maxPrice != null && minPrice.compareTo(maxPrice) > 0) {
            throw new ValidationException("Min price must be less than or equal to max price");
        }
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        
        this.orderBy = orderBy != null ? orderBy.trim() : null;
        this.sortDirection = sortDirection != null ? sortDirection.trim().toUpperCase() : null;
        this.limit = limit != null && limit > 0 ? limit : 20;
        this.offset = offset != null && offset >= 0 ? offset : 0;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public String getSearch() {
        return search;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public Boolean getRecursive() {
        return recursive;
    }

    public void setRecursive(Boolean recursive) {
        this.recursive = recursive;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }

    public BigDecimal getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(BigDecimal maxPrice) {
        this.maxPrice = maxPrice;
    }
}
