package gateway.rest.dto.cart.list;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import gateway.rest.dto.cart.CartItemResponseDTO;
import model.CartItem;

public class GetCartResponseDTO {
    public List<CartItemResponseDTO> items;
    public int count;
    public BigDecimal total;

    public GetCartResponseDTO() {
    }

    public GetCartResponseDTO(List<CartItem> items, int count, BigDecimal total) {
        this.items = new ArrayList<>();
        for (CartItem item : items) {
            this.items.add(new CartItemResponseDTO(item));
        }
        this.count = count;
        this.total = total;
    }
}
