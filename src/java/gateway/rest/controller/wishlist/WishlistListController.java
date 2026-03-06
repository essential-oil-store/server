package gateway.rest.controller.wishlist;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.wishlist.list.GetWishlistResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.wishlist.list.GetWishlistService;
import service.wishlist.list.GetWishlistCommand;
import service.wishlist.list.GetWishlistResult;

@WebServlet("/api/wishlist")
public class WishlistListController extends BaseController {

    @Inject
    private GetWishlistService getWishlistService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            GetWishlistCommand command = new GetWishlistCommand();
            GetWishlistResult result = getWishlistService.execute(command, user);
            GetWishlistResponseDTO responseDTO = new GetWishlistResponseDTO(result.getItems(), result.getCount(), result.getTotal());
            success(res, HttpServletResponse.SC_OK, "Wishlist retrieved successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
