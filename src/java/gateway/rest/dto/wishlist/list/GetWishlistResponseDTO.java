package gateway.rest.dto.wishlist.list;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.wishlist.WishlistItemResponseDTO;
import model.WishlistItem;

public class GetWishlistResponseDTO {
    public List<WishlistItemResponseDTO> items;
    public int count;
    public BigDecimal total;

    public GetWishlistResponseDTO() {
    }

    public GetWishlistResponseDTO(List<WishlistItem> items, int count, BigDecimal total) {
        this.items = new ArrayList<>();
        for (WishlistItem item : items) {
            this.items.add(new WishlistItemResponseDTO(item));
        }
        this.count = count;
        this.total = total;
    }
}
