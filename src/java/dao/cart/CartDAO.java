package dao.cart;

import java.sql.SQLException;
import java.util.List;

import model.CartItem;

public interface CartDAO {
    public CartItem findById(int id) throws SQLException;
    public CartItem findByUserAndProduct(int userId, int productId) throws SQLException;
    public List<CartItem> findByUserId(int userId) throws SQLException;
    public CartItem create(CartItem cartItem) throws SQLException;
    public CartItem update(CartItem cartItem) throws SQLException;
    public void delete(int id) throws SQLException;
    public void deleteByUserId(int userId) throws SQLException;
    public int countByUserId(int userId) throws SQLException;
}
