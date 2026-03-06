package service.wishlist.check;

public class CheckWishlistResult {
    private boolean exists;

    public CheckWishlistResult(boolean exists) {
        this.exists = exists;
    }

    public boolean isExists() {
        return exists;
    }
}
