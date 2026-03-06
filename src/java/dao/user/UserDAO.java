package dao.user;

import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

import model.User;

public interface UserDAO {
    public User findById(int id) throws SQLException;
    public User findByEmail(String email) throws SQLException;
    public List<User> findAll() throws SQLException;
    public int countAll() throws SQLException;
    public int countByDateRange(Instant startDate, Instant endDate) throws SQLException;
    public List<User> findWithFilters(
        String role,
        String status,
        Instant createdFrom,
        Instant createdTo,
        String keyword,
        String orderBy,
        String sortDirection,
        int limit,
        int offset
    ) throws SQLException;
    public int countWithFilters(
        String role,
        String status,
        Instant createdFrom,
        Instant createdTo,
        String keyword
    ) throws SQLException;
    public User create(User user) throws SQLException;
    public User update(User user) throws SQLException;
    public void delete(int id) throws SQLException;
    public int deleteByIds(List<Integer> userIds) throws SQLException;
}
