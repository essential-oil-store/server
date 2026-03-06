package dao.product;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

import model.Product;

public interface ProductDAO {
    public Product findById(int id) throws SQLException;
    public List<Product> findAll() throws SQLException;
    public List<Product> findWithPagination(int limit, int offset) throws SQLException;
    public List<Product> findWithFilters(String search, Integer categoryId, String status, BigDecimal minPrice, BigDecimal maxPrice, String orderBy, String sortDirection, int limit, int offset) throws SQLException;
    public List<Product> findWithAdminFilters(
        String search,
        Integer categoryId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String orderBy,
        String sortDirection,
        int limit,
        int offset
    ) throws SQLException;
    public List<Product> findWithFiltersByCategoryIds(String search, List<Integer> categoryIds, String status, BigDecimal minPrice, BigDecimal maxPrice, String orderBy, String sortDirection, int limit, int offset) throws SQLException;
    public int countAll() throws SQLException;
    public int countByDateRange(Instant startDate, Instant endDate) throws SQLException;
    public int countWithFilters(String search, Integer categoryId, String status, BigDecimal minPrice, BigDecimal maxPrice) throws SQLException;
    public int countWithAdminFilters(
        String search,
        Integer categoryId,
        String status,
        Instant createdFrom,
        Instant createdTo,
        BigDecimal minPrice,
        BigDecimal maxPrice
    ) throws SQLException;
    public int countWithFiltersByCategoryIds(String search, List<Integer> categoryIds, String status, BigDecimal minPrice, BigDecimal maxPrice) throws SQLException;
    public Product create(Product product) throws SQLException;
    public Product update(Product product) throws SQLException;
    public void delete(int id) throws SQLException;
    public int deleteByIds(List<Integer> productIds) throws SQLException;
}
