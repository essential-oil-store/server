package service.wishlist.list;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.wishlist.WishlistDAO;
import database.manager.DbManager;
import model.User;
import model.WishlistItem;

@RequestScoped
public class GetWishlistService {
    @Inject
    private DbManager dbManager;

    @Inject
    private WishlistDAO wishlistDAO;

    public GetWishlistResult execute(GetWishlistCommand command, User user) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<WishlistItem> items = wishlistDAO.findByUserId(user.getId());
            int count = wishlistDAO.countByUserId(user.getId());

            BigDecimal total = BigDecimal.ZERO;
            for (WishlistItem item : items) {
                if (item.getProduct() != null && item.getProduct().getPrice() != null) {
                    total = total.add(item.getProduct().getPrice());
                }
            }

            dbManager.commitTransaction();
            return new GetWishlistResult(items, count, total);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
