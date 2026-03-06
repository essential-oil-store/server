package gateway.rest.controller.wishlist;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.wishlist.remove.RemoveFromWishlistRequestDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.wishlist.remove.RemoveFromWishlistService;
import service.wishlist.remove.RemoveFromWishlistCommand;

@WebServlet("/api/wishlist/remove")
public class WishlistRemoveController extends BaseController {

    @Inject
    private RemoveFromWishlistService removeFromWishlistService;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            RemoveFromWishlistRequestDTO requestDTO = input(req, RemoveFromWishlistRequestDTO.class);
            RemoveFromWishlistCommand command = new RemoveFromWishlistCommand(requestDTO.productId);
            removeFromWishlistService.execute(command, user);
            success(res, HttpServletResponse.SC_OK, "Item removed from wishlist successfully", null);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
