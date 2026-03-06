package gateway.rest.dto.wishlist.check;

public class CheckWishlistResponseDTO {
    public boolean exists;

    public CheckWishlistResponseDTO() {
    }

    public CheckWishlistResponseDTO(boolean exists) {
        this.exists = exists;
    }
}
