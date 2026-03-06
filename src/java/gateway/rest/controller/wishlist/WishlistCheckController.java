package gateway.rest.controller.wishlist;

import java.io.IOException;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import gateway.rest.controller.BaseController;
import gateway.rest.dto.wishlist.check.CheckWishlistRequestDTO;
import gateway.rest.dto.wishlist.check.CheckWishlistResponseDTO;
import gateway.rest.filter.JwtAuthenticationFilter;
import model.User;
import service.wishlist.check.CheckWishlistService;
import service.wishlist.check.CheckWishlistCommand;
import service.wishlist.check.CheckWishlistResult;

@WebServlet("/api/wishlist/check")
public class WishlistCheckController extends BaseController {

    @Inject
    private CheckWishlistService checkWishlistService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            User user = (User) req.getAttribute(JwtAuthenticationFilter.USER_ATTRIBUTE);

            CheckWishlistRequestDTO requestDTO = query(req, CheckWishlistRequestDTO.class);
            CheckWishlistCommand command = new CheckWishlistCommand(requestDTO.productId);
            CheckWishlistResult result = checkWishlistService.execute(command, user);
            CheckWishlistResponseDTO responseDTO = new CheckWishlistResponseDTO(result.isExists());
            success(res, HttpServletResponse.SC_OK, "Wishlist check completed successfully", responseDTO);
        } catch (Exception e) {
            error(res, e);
        }
    }
}
