package service.wishlist.list;

import java.math.BigDecimal;
import java.util.List;
import model.WishlistItem;

public class GetWishlistResult {
    private List<WishlistItem> items;
    private int count;
    private BigDecimal total;

    public GetWishlistResult(List<WishlistItem> items, int count, BigDecimal total) {
        this.items = items;
        this.count = count;
        this.total = total;
    }

    public List<WishlistItem> getItems() {
        return items;
    }

    public int getCount() {
        return count;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
