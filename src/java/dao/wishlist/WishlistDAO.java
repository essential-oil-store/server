package dao.wishlist;

import java.sql.SQLException;
import java.util.List;

import model.WishlistItem;

public interface WishlistDAO {
    public WishlistItem findById(int id) throws SQLException;
    public WishlistItem findByUserAndProduct(int userId, int productId) throws SQLException;
    public List<WishlistItem> findByUserId(int userId) throws SQLException;
    public WishlistItem create(WishlistItem wishlistItem) throws SQLException;
    public void delete(int id) throws SQLException;
    public void deleteByUserAndProduct(int userId, int productId) throws SQLException;
    public void deleteByUserId(int userId) throws SQLException;
    public int countByUserId(int userId) throws SQLException;
    public boolean exists(int userId, int productId) throws SQLException;
}
