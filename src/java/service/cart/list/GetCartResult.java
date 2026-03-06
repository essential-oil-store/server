package service.cart.list;

import java.math.BigDecimal;
import java.util.List;
import model.CartItem;

public class GetCartResult {
    private List<CartItem> items;
    private int count;
    private BigDecimal total;

    public GetCartResult(List<CartItem> items, int count, BigDecimal total) {
        this.items = items;
        this.count = count;
        this.total = total;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public int getCount() {
        return count;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
