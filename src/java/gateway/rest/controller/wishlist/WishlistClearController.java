package gateway.rest.controller.wishlist;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.wishlist.clear.ClearWishlistService;
import service.wishlist.clear.ClearWishlistCommand;

@WebServlet("/api/wishlist/clear")
public class WishlistClearController extends BaseController {

    @Inject
    private ClearWishlistService clearWishlistService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            ClearWishlistCommand command = new ClearWishlistCommand();
            clearWishlistService.execute(command, user);
            success(res, HttpServletResponse.SC_OK, "Wishlist cleared successfully", null);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
