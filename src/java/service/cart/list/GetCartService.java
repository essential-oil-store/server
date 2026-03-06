package service.cart.list;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;

import dao.cart.CartDAO;
import database.manager.DbManager;
import model.CartItem;
import model.User;

@RequestScoped
public class GetCartService {
    @Inject
    private DbManager dbManager;

    @Inject
    private CartDAO cartDAO;

    public GetCartResult execute(GetCartCommand command, User user) throws SQLException {
        try {
            dbManager.beginTransaction();

            List<CartItem> items = cartDAO.findByUserId(user.getId());
            int count = cartDAO.countByUserId(user.getId());

            BigDecimal total = BigDecimal.ZERO;
            for (CartItem item : items) {
                if (item.getProduct() != null && item.getProduct().getPrice() != null) {
                    BigDecimal itemTotal = item.getProduct().getPrice()
                        .multiply(new BigDecimal(item.getQuantity()));
                    total = total.add(itemTotal);
                }
            }

            dbManager.commitTransaction();
            return new GetCartResult(items, count, total);
        } catch (Exception e) {
            dbManager.rollbackTransaction();
            throw e;
        } finally {
            dbManager.endTransaction();
        }
    }
}
